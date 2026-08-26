<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Failure</title>
</head>
<body>
<h1><marquee>Registration Failure</marquee></h1>
<% String name = (String)session.getAttribute("name"); %>
<h2>Hey <%= name %>, you could not get registered in the app</h2>
</body>
</html>