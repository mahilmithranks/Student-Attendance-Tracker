package com.school;

public class Course {

    // static variable to keep track of next course ID
    private static int nextCourseIdCounter = 101;

    // instance variables
    private int courseId;
    private String courseName;

    // Constructor to initialize course details
    public Course(String courseName) {
        this.courseId = nextCourseIdCounter++; // auto increment
        this.courseName = courseName;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Course ID: C" + courseId + ", Course Name: " + courseName);
    }
}
