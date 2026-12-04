<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isErrorPage="true" %>

<!DOCTYPE html>
<html>
<head>
    <title>Error 404</title>
</head>
<body>

    <h1>Error 404 - Page Not Found</h1>

    <p>The requested page does not exist.</p>

    <a href="<%= request.getContextPath() %>/">
        Back to home
    </a>

</body>
</html>