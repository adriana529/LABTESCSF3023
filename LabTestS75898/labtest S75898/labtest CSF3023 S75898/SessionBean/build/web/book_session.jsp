<%-- 
    Document   : schedule
    Created on : 16 Jun 2026, 2:55:34 PM
    Author     : MP2-4
--%>


<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Booking Session Form</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 50px;
                background-color: #f9f9f9;
            }
            .form-container {
                background: white;
                padding: 25px;
                border-radius: 8px;
                box-shadow: 0 2px 5px rgba(0,0,0,0.1);
                width: 400px;
            }
            input[type="text"], input[type="number"] {
                width: 100%;
                padding: 8px;
                margin: 8px 0;
                box-sizing: border-box;
            }
            input[type="submit"] {
                background-color: #007bff;
                color: white;
                padding: 10px 15px;
                border: none;
                border-radius: 4px;
                cursor: pointer;
            }
        </style>
    </head>
    <body>
        <div class="form-container">
            

                <form action="BookSessionServlet" method="POST">

                <label>Student Name:</label>
                <input type="text" name="name" value="<c:out value='${SessionBean.student_name}' />" required />

                <label>Branch Location:</label>
                <input type="text" name="course" value="<c:out value='${SessionBean.branch_location}' />" required />

                <label>Lesson Type:</label>
                <input type="text" name="course" value="<c:out value='${SessionBean.lesson_type}' />" required />

                <br/><br/>
                <input type="submit" value="Save Data" />
                <a href="session?action=list" style="margin-left: 15px;">Cancel</a>
            </form>
        </div>
    </body>
</html>