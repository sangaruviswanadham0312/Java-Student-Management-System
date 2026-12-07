package com.student;

import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentService service = new StudentServiceImpl(sc);

        int choice = 0;

        do {

            System.out.println("\n========================================");
            System.out.println("       STUDENT MANAGEMENT SYSTEM");
            System.out.println("========================================");

            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");

            System.out.println("========================================");

            System.out.print("Enter Your Choice: ");

            try {

                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        service.addStudent();
                        break;

                    case 2:
                        service.searchStudent();
                        break;

                    case 3:
                        service.updateStudent();
                        break;

                    case 4:
                        service.deleteStudent();
                        break;

                    case 5:
                        service.displayAllStudents();
                        break;

                    case 6:
                        System.out.println("Thank You for Using Student Management System!");
                        break;

                    default:
                        System.out.println("Invalid Choice! Please Try Again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Invalid Input! Please Enter Valid Numbers.");
            }

        } while (choice != 6);

        sc.close();
    }
}