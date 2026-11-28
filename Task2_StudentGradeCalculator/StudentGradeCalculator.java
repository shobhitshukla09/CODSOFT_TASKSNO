import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalMarks = 0;
        int numberOfSubjects = 5;

        System.out.println("================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        // Enter marks for 5 subjects
        for (int i = 1; i <= numberOfSubjects; i++) {

            System.out.print("Enter marks for subject " + i + " (out of 100): ");

            int marks = sc.nextInt();

            // Validate marks
            while (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Enter marks between 0 and 100.");
                System.out.print("Enter marks again: ");
                marks = sc.nextInt();
            }

            totalMarks += marks;
        }

        // Calculate average and percentage
        double average = (double) totalMarks / numberOfSubjects;
        double percentage = (totalMarks / (double) (numberOfSubjects * 100)) * 100;

        // Display grade
        String grade;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        // Display result
        System.out.println("\n================================");
        System.out.println("         STUDENT RESULT");
        System.out.println("================================");

        System.out.println("Total Marks: " + totalMarks + " / 500");
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Grade: " + grade);

        if (grade.equals("F")) {
            System.out.println("Result: Fail");
        } else {
            System.out.println("Result: Pass");
        }

        System.out.println("================================");
        System.out.println("Thank you!");

        sc.close();
    }
}