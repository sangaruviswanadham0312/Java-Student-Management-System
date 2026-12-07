package com.student;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentServiceImpl implements StudentService {

    private final ArrayList<Student> students = new ArrayList<>();
    private final Scanner sc;

    public StudentServiceImpl(Scanner sc) {
        this.sc = sc;
    }

    // 1. Add Student
    @Override
    public void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.println("Student ID Already Exists!");
                return;
            }
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Course Name: ");
        String course = sc.nextLine();

        System.out.print("Enter Student Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        if (id <= 0 || age <= 0 || name.isBlank()
                || course.isBlank() || !Double.isFinite(marks)
                || marks < 0 || marks > 100) {

            System.out.println("Invalid Student Details!");
            return;
        }

        Student student = new Student(id, name, age, course, marks);

        students.add(student);

        System.out.println("Student Added Successfully!");
    }

    // 2. Search Student
    @Override
    public void searchStudent() {

        System.out.print("Enter Student ID to Search: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.println("Student Found!");

                student.displayStudent();

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 3. Update Student
    @Override
    public void updateStudent() {

        System.out.print("Enter Student ID to Update: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Student student : students) {

            if (student.getStudentId() == id) {

                System.out.print("Enter New Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter New Age: ");
                int age = Integer.parseInt(sc.nextLine());

                System.out.print("Enter New Course: ");
                String course = sc.nextLine();

                System.out.print("Enter New Marks: ");
                double marks = Double.parseDouble(sc.nextLine());

                if (age <= 0 || name.isBlank()
                        || course.isBlank() || !Double.isFinite(marks)
                        || marks < 0 || marks > 100) {

                    System.out.println("Invalid Student Details!");
                    return;
                }

                student.setStudentName(name);
                student.setAge(age);
                student.setCourse(course);
                student.setMarks(marks);

                System.out.println("Student Updated Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 4. Delete Student
    @Override
    public void deleteStudent() {

        System.out.print("Enter Student ID to Delete: ");
        int id = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getStudentId() == id) {

                students.remove(i);

                System.out.println("Student Deleted Successfully!");

                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 5. Display All Students
    @Override
    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println("No Students Available!");

            return;
        }

        System.out.println("\n===== ALL STUDENT DETAILS =====");

        for (Student student : students) {

            student.displayStudent();
        }

        System.out.println("Total Students: " + students.size());
    }
}