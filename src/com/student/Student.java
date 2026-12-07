package com.student;

public class Student {

    private int studentId;
    private String studentName;
    private int age;
    private String course;
    private double marks;

    public Student() {
    }

    public Student(int studentId, String studentName,
                   int age, String course, double marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.course = course;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void displayStudent() {

        System.out.println("--------------------------------");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Age          : " + age);
        System.out.println("Course       : " + course);
        System.out.println("Marks        : " + marks);
        System.out.println("--------------------------------");
    }
}