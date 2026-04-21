<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<html>
<head>
  <title>Danh sách món ăn</title>
</head>
<body>
<h1>Danh sách sản phẩm tìm được</h1>

<!-- Hiển thị thông báo -->
<p>${message}</p>

<p>Loại món ăn: ${category}</p>
<p>Số lượng sản phẩm: ${limit}</p>

<!-- Ví dụ về hiển thị sản phẩm (giả lập) -->
<ul>
  <c:forEach var="i" begin="1" end="${limit}" step="1">
    <li>Đơn hàng ${i} - Món ăn loại ${category}</li>
  </c:forEach>
</ul>
</body>
</html>