<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
String word=(String)session.getAttribute("word");
%>
<h1><%=word%></h1>

<a href="logout">LogOut</a>

</body>
</html>