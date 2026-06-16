/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lab.bean;

import java.io.Serializable;
import java.util.List;
/**
 *
 * @author MP2-4
 */
public class SessionBean implements Serializable{

    
   //declare
    private String sessionId; 
    private String studentName; 
    private String branchLocation; 
    private String lessonType; 
    private String status;
    
    //constructor - no argunment 
    public SessionBean(){}
    
  

    public SessionBean(String studentName, String branchLocation, String lessonType) {
        this.studentName = studentName; 
        this.branchLocation = branchLocation; 
        this.lessonType = lessonType; 
    }
    
     public SessionBean(String sessionId, String studentName, String branchLocation, String lessonType, String status){
         this.sessionId = sessionId;
         this.studentName = studentName;
         this.branchLocation = branchLocation; 
         this.lessonType = lessonType; 
         this.status = status; 
     }
    
    //getters and setters 
    public String getSessionId (){
        return sessionId; 
    }
    
    public void setSession_id(String sessionId){
        this.sessionId = sessionId;
    }
    
    public String getStudentName (){
        return studentName; 
    }
    
    public void setStudent_name (String studentName){
        this.studentName = studentName;
    }
    
    public String getBranchLocation (){
        return branchLocation; 
    }
    
    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation; 
    }
    
    public String getLessonType (){
        return lessonType; 
    }
    
    public void setLessonType(String lessonType){
        this.lessonType = lessonType;
    }
    
    public String getStatus(){
        return status; 
    }
    
    public void setStatus(String status){
        this.status = status; 
    }
}
