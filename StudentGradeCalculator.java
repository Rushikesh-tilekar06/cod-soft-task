import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int total = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextInt();

            // basic validation
            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print("Invalid marks! Enter again (0-100): ");
                marks[i] = sc.nextInt();
            }

            total += marks[i];
        }

        double average = (double) total / n;
        char grade = calculateGrade(average);

        System.out.println("\n----- Result -----");
        System.out.println("Total Marks: " + total + " out of " + (n * 100));
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }

    static char calculateGrade(double average) {
        if (average >= 90) {
            return 'A';
        } else if (average >= 75) {
            return 'B';
        } else if (average >= 60) {
            return 'C';
        } else if (average >= 40) {
            return 'D';
        } else {
            return 'F';
        }
    }
}
