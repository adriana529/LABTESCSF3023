<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Schedule View</title>
        <style>
            body {
                font-family: Arial, sans-serif;
                margin: 30px;
                background-color: #f9f9f9;
            }
            table {
                width: 100%;
                border-collapse: collapse;
                margin-top: 20px;
                background: white;
            }
            th, td {
                border: 1px solid #ddd;
                padding: 12px;
                text-align: left;
            }
            th {
                background-color: #007bff;
                color: white;
            }
            tr:nth-child(even) {
                background-color: #f2f2f2;
            }
            .btn {
                padding: 8px 12px;
                text-decoration: none;
                border-radius: 4px;
                color: white;
            }
            .btn-add {
                background-color: #28a745;
            }
            .btn-edit {
                background-color: #ffc107;
                color: black;
            }
            .btn-delete {
                background-color: #dc3545;
            }
        </style>
    </head>
    <body>
        <h2>Schedule Details </h2>
        
        <table class="table table-bordered table-striped">
                <thead class="thead-dark">
                    <tr>
                        <th>Student Name</th>
                        <th>Branch Location</th>
                        <th>Lesson Type</th>
                    </tr>

        
            <c:forEach var="student" items="${listSession}">
                <tr>
                    <td><c:out value="${student.student_name}" /></td>
                    <td><c:out value="${student.branch_location}" /></td>
                    <td><c:out value="${student.lesson_type}" /></td>
                    <td>
                        
                        <a href="students?action=delete&id=${session.id}" class="btn btn-delete" 
                           onclick="return confirm('Are you sure you want to delete this session?');">Delete</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </body>
</html>
