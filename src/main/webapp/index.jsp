<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>BT1 - Bai 4</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; line-height: 1.5; }
        ul { padding-left: 20px; }
    </style>
</head>
<body>
<h1>Bai 4 - Toi uu hoa luu tru Va Redirect Trang Chi Tiet</h1>
<ul>
    <li><a href="${pageContext.request.contextPath}/foods/new">Trang them mon an voi UUID va redirect</a></li>
</ul>
<p>Bai nay la ban nang cap: doi ten file de tranh trung, gioi han 2MB va redirect sang trang chi tiet.</p>
</body>
</html>
