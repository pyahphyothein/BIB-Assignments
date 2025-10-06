package main.java.Assignment5;

public class Student {
    private int studentID;
    private String firstName;
    private String lastName;
    private double gpa;
    private boolean isEnrolled;

    // Constructor
    public Student(int studentID, String firstName, String lastName, double gpa) {
        this.studentID = studentID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gpa = gpa;
        this.isEnrolled = true; // Default to enrolled
    }

    // Getters
    public int getStudentID() { return studentID; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public double getGpa() { return gpa; }
    public boolean isEnrolled() { return isEnrolled; }

    // Setters
    public void setGpa(double gpa) { this.gpa = gpa; }
    public void setEnrolled(boolean isEnrolled) { this.isEnrolled = isEnrolled; }

    // Full name
    public String getStudentFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentID +
                ", Name: " + getStudentFullName() +
                ", GPA: " + gpa +
                ", Enrolled: " + (isEnrolled ? "Yes" : "No");
    }
}
