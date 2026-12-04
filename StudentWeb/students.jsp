<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
</head>
<body>

    <h1>Student list</h1>
    <p>This is the students page.</p>

    <!-- 1. Expression Language -->
    <h2>Expression Language Test</h2>
    <p>Student name: ${param.name}</p>

    <!-- 2. JSTL : Condition -->
    <h2>JSTL - Condition</h2>

    <c:if test="${empty param.name}">
        <p>No student name provided.</p>
    </c:if>

    <!-- 3. JSTL : Affichage -->
    <h2>JSTL - Output</h2>

    <p>Student name: <c:out value="${param.name}"/></p>

    <!-- 4. JSTL : Boucle -->
    <h2>JSTL - Loop</h2>

    <ul>
        <c:forEach var="i" begin="1" end="5">
            <li>Student ${i}</li>
        </c:forEach>
    </ul>

    <!-- 5. JSTL : Variable -->
    <h2>JSTL - Variable</h2>

    <c:set var="section" value="GL"/>

    <p>Section: <c:out value="${section}"/></p>

    <a href="index.jsp">Back to home</a>

</body>
</html>