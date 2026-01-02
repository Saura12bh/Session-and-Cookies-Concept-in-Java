<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="jakarta.servlet.http.HttpSession"%>

<%
	HttpSession session1 = request.getSession(false);

    String name = "";
    String email = "";

    if (session1 != null) {
        name = (String) session1.getAttribute("studentName");
        email = (String) session1.getAttribute("email");
    } else {
        response.sendRedirect("Login.html");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Dashboard</title>
</head>
<body>

<h1>Student Dashboard</h1>

<marquee behavior="scroll" direction="left" scrollamount="4">
    Welcome <%= (name != null ? name : "") %> to Student Dashboard <br>
    Welcome <%= (email != null ? email : "") %> to Student Dashboard
</marquee>

<form action="logoutUserServlet" method="post">
<input type="submit" value="logout">
</form>
</body>
</html>
