<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Bai 4 - Food Detail</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .message { color: #0a7d35; }
        .error { color: #b00020; }
    </style>
</head>
<body>
<h2>Chi tiet mon an - Bai 4</h2>
<c:if test="${not empty message}">
    <p class="message">${message}</p>
</c:if>
<c:if test="${not empty error}">
    <p class="error">${error}</p>
</c:if>
<c:if test="${not empty food}">
    <p>Trang nay chi co o bai 4 vi yeu cau redirect sau khi luu.</p>
    <p>ID: ${food.id}</p>
    <p>Ten mon: ${food.name}</p>
    <p>Danh muc: ${food.category}</p>
    <p>Gia tien: ${food.price}</p>
    <p>Ten file goc: ${food.imageOriginalName}</p>
    <p>Ten file luu tren server: ${food.imageStoredName}</p>
    <p>Duong dan vat ly: ${food.imagePath}</p>
</c:if>
</body>
</html>
