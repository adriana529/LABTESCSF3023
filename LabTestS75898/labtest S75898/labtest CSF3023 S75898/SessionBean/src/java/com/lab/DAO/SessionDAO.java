/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.DAO;

import com.lab.bean.SessionBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author MP2-4
 */
public class SessionDAO {
  
    private String url = "jdbc:mysql://localhost:3306/drivesmart_db"; 
    private String user = "admin";
    private String pass = "admin123";
    
    private static final String SELECT_ALL_SESSION = "SELECT student_name , branch_location , lesson_type * FROM trainning_sessions;";

    protected Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) { e.printStackTrace(); }
        return conn;
    }

     //insert method 
    public void bookSession( SessionBean session) throws SQLException {
        String sql = "INSERT INTO training_sessions (student_name, branch_location, lesson_type) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, session.getSessionId());
            ps.setString(2, session.getStudentName());
            ps.setString(3, session.getBranchLocation());
            ps.setString(4, session.getLessonType());
            ps.setString(5, session.getStatus());
            ps.executeUpdate();
        }
    }
    
    //retrieve method 
     public List<SessionBean> getAllSession() {
        List<SessionBean> session = new ArrayList<>();
        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_SESSION)) {
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                String studentName = rs.getString("studentName");
                String branchLocation = rs.getString("branchLocation");
                String lessonType = rs.getString("lessonType");
                
                session.add(new SessionBean(studentName, branchLocation, lessonType));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return session;
    }
}

