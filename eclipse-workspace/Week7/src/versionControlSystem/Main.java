package versionControlSystem;

public class Main {

    public static void main(String[] args) {
        System.out.println("Student Management System Started");

        Student student = new Student("Wini", 20);
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());

        GradeCalculator calculator = new GradeCalculator();
        calculator.calculateAverage(85, 90, 80);
    }
}
