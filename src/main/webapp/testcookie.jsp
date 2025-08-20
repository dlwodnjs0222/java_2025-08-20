<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
	<head>
		<meta charset="UTF-8">
		<title>Insert title here</title>
	</head>
	<body>
		<%
			Cookie cokie = new Cookie("userId", "test");
			cokie.setMaxAge(30);
			response.addCookie(cokie);
		
			Cookie kies[] = request.getCookies();
			if(kies != null){
				for(Cookie cookie : kies){
					out.println(cookie.getName() + " = ");
					out.println(cookie.getValue() + "<br>");
				}
			}
		%>
	</body>
</html>