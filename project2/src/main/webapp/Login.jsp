<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 <%@page import="jakarta.servlet.http.Cookie" %>
 <%@page import="jakarta.servlet.RequestDispatcher" %>
 <%@page import="jakarta.servlet.http.Cookie" %>
 <%
 String email=request.getParameter("email");
	String password=request.getParameter("password");
	if(email!=null){
	if(email.equalsIgnoreCase("administrator@kce.ac.in")) {
		RequestDispatcher rd = request.getRequestDispatcher("Admin.jsp");
		rd.forward(request, response);
	}
	else {
		Cookie c=new Cookie("email",email.split("@")[0]);
		response.addCookie(c);
		RequestDispatcher rd = request.getRequestDispatcher("User.jsp");
		rd.forward(request, response);	
	}
	}
 %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="Login.jsp" method=post>
<label>
Email:
</label>
<input type="email" name="email"><br>
<label>Password:</label>
<input type="password" name="password"><br>
<input type="submit" value="login">
<input type="reset" value="reset">
</form>
</body>
</html>