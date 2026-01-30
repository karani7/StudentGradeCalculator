import java.util.ArrayList;
import java.util.Scanner;

/**
 * Student Grade Calculator
 * This program allows you to:
 * - Input multiple grades for a student
 * - Calculate the average grade
 * - Determine the letter grade based on the average
 */
public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>();

        System.out.println("=== Student Grade Calculator ===\n");

        // Input student name
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();

        // Input grades
        System.out.println("\nEnter grades (0-100). Type -1 when finished:");

        while (true) {
            System.out.print("Grade: ");
            double grade = scanner.nextDouble();

            if (grade == -1) {
                break;
            }

            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade! Please enter a value between 0 and 100.");
                continue;
            }

            grades.add(grade);
        }

        // Check if any grades were entered
        if (grades.isEmpty()) {
            System.out.println("\nNo grades entered. Exiting program.");
            scanner.close();
            return;
        }

        // Calculate average
        double average = calculateAverage(grades);

        // Determine letter grade
        String letterGrade = getLetterGrade(average);

        // Display results
        displayResults(studentName, grades, average, letterGrade);

        scanner.close();
    }

    /**
     * Calculates the average of all grades
     * @param grades ArrayList of grade values
     * @return The average grade
     */
    public static double calculateAverage(ArrayList<Double> grades) {
        double sum = 0;

        for (double grade : grades) {
            sum += grade;
        }

        return sum / grades.size();
    }

    /**
     * Determines letter grade based on average
     * @param average The numerical average
     * @return Letter grade (A, B, C, D, or F)
     */
    public static String getLetterGrade(double average) {
        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    /**
     * Displays the final results in a formatted way
     */
    public static void displayResults(String name, ArrayList<Double> grades,
                                      double average, String letterGrade) {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("GRADE REPORT FOR: " + name);
        System.out.println("=".repeat(40));

        System.out.println("\nGrades entered:");
        for (int i = 0; i < grades.size(); i++) {
            System.out.printf("  Grade %d: %.2f\n", i + 1, grades.get(i));
        }

        System.out.println("\n" + "-".repeat(40));
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Letter Grade: " + letterGrade);
        System.out.println("=".repeat(40));
    }
}