/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ategaqueuelinked;

/**
 *
 * @author User
 */
public class Student {
    private int studentId;
    private String name;
    private String course;
    
    //Constructor
    public Student(int studentId, String name, String course) {
        this.studentId = studentId;
        this.name =name;
        this.course = course;
    }
    
    //Getters
    public int getStudentId() {
        return studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getCourse() {
        return name;
    }
    
    // toString method for easy printing

    /**
     *
     * @return
     */
    @Override

    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                , course='" + course + '\'' +
                '}';
                
                
    }
}

