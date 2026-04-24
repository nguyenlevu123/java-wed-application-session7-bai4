package com.re.restaurant.controller;

import com.re.restaurant.model.Food;
import com.re.restaurant.store.FoodStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Controller
@RequestMapping("/foods")
public class FoodController {
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Khai vi", "Mon chinh", "Do uong", "Trang mieng", "Topping");
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        if (!model.containsAttribute("food")) {
            model.addAttribute("food", new Food());
        }
        return "food-form";
    }

    @PostMapping
    public String createFood(@ModelAttribute("food") Food food,
                             @RequestParam("image") MultipartFile file,
                             RedirectAttributes redirectAttributes) {
        String validationError = validate(file, food.getPrice());
        if (validationError != null) {
            redirectAttributes.addFlashAttribute("error", validationError);
            redirectAttributes.addFlashAttribute("food", food);
            return "redirect:/foods/new";
        }

        try {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists() && !uploadDir.mkdirs()) {
                throw new IOException("Khong the tao thu muc upload");
            }

            String originalName = file.getOriginalFilename();
            String storedName = UUID.randomUUID() + "_" + originalName;
            File targetFile = new File(uploadDir, storedName);
            file.transferTo(targetFile);

            food.setImageOriginalName(originalName);
            food.setImageStoredName(storedName);
            food.setImagePath(targetFile.getAbsolutePath());

            Food savedFood = FoodStore.save(food);

            System.out.println("Mon vua them: " + savedFood.getName() + " | " + savedFood.getCategory()
                    + " | " + savedFood.getPrice() + " | " + savedFood.getImagePath());
            System.out.println("Tong so mon hien tai: " + FoodStore.size());

            redirectAttributes.addFlashAttribute("message", "Them mon an thanh cong");
            return "redirect:/foods/" + savedFood.getId();
        } catch (IOException ex) {
            redirectAttributes.addFlashAttribute("error", "Luu file that bai: " + ex.getMessage());
            redirectAttributes.addFlashAttribute("food", food);
            return "redirect:/foods/new";
        }
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable int id, Model model) {
        Food food = FoodStore.findById(id);
        if (food == null) {
            model.addAttribute("error", "Khong tim thay mon an co id = " + id);
            return "food-detail";
        }
        model.addAttribute("food", food);
        return "food-detail";
    }

    private String validate(MultipartFile file, double price) {
        if (file == null || file.isEmpty()) {
            return "Ban phai chon anh truoc khi submit";
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null) {
            return "Ten file khong hop le";
        }

        String lowerName = originalName.toLowerCase(Locale.ROOT);
        if (!(lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || lowerName.endsWith(".png"))) {
            return "Chi chap nhan file .jpg, .jpeg, .png";
        }

        if (price < 0) {
            return "Gia mon an phai >= 0";
        }

        return null;
    }
}
