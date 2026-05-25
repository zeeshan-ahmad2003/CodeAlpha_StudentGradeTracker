import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Step 1: Ask how many students
        System.out.print("Enter number of students: ");
        int numberOfStudents = scanner.nextInt();
        scanner.nextLine(); // clears the buffer

        // Step 2: Create lists to store names and grades
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Double> grades = new ArrayList<>();

        // Step 3: Loop to enter each student
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.print("Enter name of student " + (i + 1) + ": ");
            String name = scanner.nextLine();

            System.out.print("Enter grade for " + name + " (0 - 100): ");
            double grade = scanner.nextDouble();
            scanner.nextLine(); // clears the buffer

            names.add(name);
            grades.add(grade);
        }

        System.out.println("\nStudents entered successfully!");

        // Step 4: Calculate highest, lowest, average
        double total = 0;
        double highest = grades.get(0);
        double lowest = grades.get(0);

        for (int i = 0; i < grades.size(); i++) {
            double grade = grades.get(i);
            total = total + grade;

            if (grade > highest) {
                highest = grade;
            }
            if (grade < lowest) {
                lowest = grade;
            }
        }

        double average = total / grades.size();

        // Step 5: Display the report
        System.out.println("\n===== STUDENT GRADE REPORT =====");
        for (int i = 0; i < names.size(); i++) {
            System.out.println("Student: " + names.get(i) + " | Grade: " + grades.get(i) + " | Letter: " + getLetterGrade(grades.get(i)));
        }
        System.out.println("=================================");
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);
        System.out.println("Average Score : " + average);
        System.out.println("=================================");
    }
    // Method to convert number grade to letter grade
    static String getLetterGrade(double grade) {
        if (grade >= 90) {
            return "A";
        } else if (grade >= 80) {
            return "B";
        } else if (grade >= 70) {
            return "C";
        } else if (grade >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}