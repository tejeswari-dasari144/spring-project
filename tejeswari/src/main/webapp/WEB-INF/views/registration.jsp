<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Registration</h2>
    <form action="registration" method="post">
        Username: <input type="text" name="username" required /><br/>
        Password: <input type="password" name="password" required /><br/>
        email:<input type="text" name="email" required /><br/>
        <input type="submit" value="registration"/>
    </form>
    <br/>
    <a href="login">Login here.</a>
    
</body>
</html>