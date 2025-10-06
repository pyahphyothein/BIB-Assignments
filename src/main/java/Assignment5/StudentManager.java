package main.java.Assignment5;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> studentList;

    public StudentManager() {
        studentList = new ArrayList<>();
    }

    public void addStudent(Student student) {
        studentList.add(student);
    }

    public boolean removeStudent(int studentID) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getStudentID() == studentID) {
                studentList.remove(i);
                return true;
            }
        }
        return false;
    }

    public Student findStudent(int studentID) {
        for (Student student : studentList) {
            if (student.getStudentID() == studentID) {
                return student;
            }
        }
        return null;
    }

    public void printAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public void printEnrolledStudents() {
        boolean found = false;
        for (Student student : studentList) {
            if (student.isEnrolled()) {
                System.out.println(student);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No enrolled students found.");
        }
    }

    public double getAverageGpa() {
        double total = 0;
        int count = 0;
        for (Student student : studentList) {
            if (student.isEnrolled()) {
                total += student.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : total / count;
    }

    public void updateEnrollmentStatus(int studentID, boolean status) {
        Student student = findStudent(studentID);
        if (student != null) {
            student.setEnrolled(status);
            System.out.println("Enrollment status updated.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void updateGpa(int studentID, double newGpa) {
        Student student = findStudent(studentID);
        if (student != null) {
            student.setGpa(newGpa);
            System.out.println("GPA updated.");
        } else {
            System.out.println("Student not found.");
        }
    }
}

