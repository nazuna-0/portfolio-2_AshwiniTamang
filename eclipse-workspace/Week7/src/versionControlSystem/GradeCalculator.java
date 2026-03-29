package versionControlSystem;

public class GradeCalculator {

    /**
     * Calculates and prints average grade
     */
    public void calculateAverage(int g1, int g2, int g3) {
        int average = (g1 + g2 + g3) / 3;
        System.out.println("Average Grade: " + average);
    }
}
