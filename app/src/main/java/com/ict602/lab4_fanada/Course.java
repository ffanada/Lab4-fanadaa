package com.ict602.lab4_fanada;

public class Course {
    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public String getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    String courseId;
    String courseName;

    public Course(){}

}
