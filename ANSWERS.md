# Bai 4

- Ten file duoc sinh duy nhat theo quy tac `UUID_originalName` de tranh ghi de.
- Sau khi luu thanh cong, controller `redirect:/foods/{id}` de mo trang chi tiet.
- `RedirectAttributes` duoc dung de truyen thong bao thanh cong sau redirect.
- `food-detail.jsp` hien thi day du thong tin mon an va duong dan vat ly cua file.
- `AppInitializer.customizeRegistration(...)` da cau hinh:
  - `maxFileSize = 2MB`
  - `maxRequestSize = 2MB`
- Khac voi bai 3:
  - bai 4 co xu ly tranh trung ten file
  - bai 4 co `GET /foods/{id}` de hien thi trang chi tiet
  - bai 4 su dung redirect sau khi submit, khong tra ket qua truc tiep
