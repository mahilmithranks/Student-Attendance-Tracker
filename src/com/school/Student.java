package com.school;

public class Student {

    // static variable to keep track of next student ID
    private static int nextStudentIdCounter = 1;

    // instance variables
    private int studentId;
    private String name;

    // Constructor to initialize student details
    public Student(String name) {
        this.studentId = nextStudentIdCounter++; // auto increment
        this.name = name;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Student ID: S" + studentId + ", Name: " + name);
    }
}
