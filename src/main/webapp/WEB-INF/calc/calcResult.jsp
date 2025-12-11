<%--
  Created by IntelliJ IDEA.
  User: Lenovo
  Date: 2025-12-11
  Time: 오후 2:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>NUM1 ${param.num1}</h1>
<h1>NUM2 ${param.num2}</h1>
<h1>SUM ${Integer.parseInt(param.num2) + Integer.parseInt(param.num1)}</h1>
</body>
</html>
