package versionControlSystem;

public class Student {

    private String name;
    private int age;

    /**
     * Constructor
     * @param name student name
     * @param age student age
     */
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Gets student name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets student age
     */
    public int getAge() {
        return age;
    }
}
