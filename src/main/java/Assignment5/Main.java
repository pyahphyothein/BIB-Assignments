package main.java.Assignment5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n--- Student Manager Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Find Student");
            System.out.println("4. Print All Students");
            System.out.println("5. Get Average GPA of Enrolled Students");
            System.out.println("6. Update Student Enrollment Status");
            System.out.println("7. Update Student GPA");
            System.out.println("8. Print Enrolled Students");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter Student ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        // Check for duplicate ID
                        if (manager.findStudent(id) != null) {
                            System.out.println("The user is being haved!!");
                            break; // Stop adding this student
                        }

                        System.out.print("Enter First Name: ");
                        String firstName = scanner.nextLine();

                        System.out.print("Enter Last Name: ");
                        String lastName = scanner.nextLine();

                        System.out.print("Enter GPA: ");
                        double gpa = Double.parseDouble(scanner.nextLine());

                        Student student = new Student(id, firstName, lastName, gpa);
                        manager.addStudent(student);
                        System.out.println("Student added successfully!");
                    } catch (Exception e) {
                        System.out.println("Invalid input. Please try again.");
                    }
                    break;


                case 2:
                    try {
                        System.out.print("Enter Student ID to remove: ");
                        int removeId = Integer.parseInt(scanner.nextLine());
                        if (manager.removeStudent(removeId)) {
                            System.out.println("Student removed successfully.");
                        } else {
                            System.out.println("Student not found.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter Student ID to find: ");
                        int findId = Integer.parseInt(scanner.nextLine());
                        Student student = manager.findStudent(findId);
                        if (student != null) {
                            System.out.println("Student found: " + student);
                        } else {
                            System.out.println("Student not found.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                case 4:
                    manager.printAllStudents();
                    break;

                case 5:
                    double avgGpa = manager.getAverageGpa();
                    System.out.printf("Average GPA of enrolled students: %.2f%n", avgGpa);
                    break;

                case 6:
                    try {
                        System.out.print("Enter Student ID to update enrollment status: ");
                        int enrollId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter new enrollment status (true/false): ");
                        boolean status = Boolean.parseBoolean(scanner.nextLine());

                        manager.updateEnrollmentStatus(enrollId, status);
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                case 7:
                    try {
                        System.out.print("Enter Student ID to update GPA: ");
                        int gpaId = Integer.parseInt(scanner.nextLine());

                        System.out.print("Enter new GPA (0.0 - 4.0): ");
                        double newGpa = Double.parseDouble(scanner.nextLine());

                        if (newGpa < 0.0 || newGpa > 4.0) {
                            System.out.println("GPA must be between 0.0 and 4.0.");
                            break;
                        }

                        manager.updateGpa(gpaId, newGpa);
                    } catch (Exception e) {
                        System.out.println("Invalid input.");
                    }
                    break;

                case 8:
                    manager.printEnrolledStudents();
                    break;

                case 9:
                    System.out.println("Goodbye!");
                    scanner.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Choose 1-9.");
            }
        }
    }
}
