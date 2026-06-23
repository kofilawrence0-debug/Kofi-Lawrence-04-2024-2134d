import java.util.Scanner;

public class StudentInformation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Variables and data types
        String studentName;
        int age;
        double score;

        // Input
        System.out.print("Enter student name: ");
        studentName = input.nextLine();

        System.out.print("Enter student age: ");
        age = input.nextInt();

        System.out.print("Enter student score: ");
        score = input.nextDouble();

        // Output
        System.out.println("\n--- Student Information ---");
        System.out.println("Name: " + studentName);
        System.out.println("Age: " + age);
        System.out.println("Score: " + score);

        // Conditions
        if (score >= 80) {
            System.out.println("Grade: A");
            System.out.println("Status: Excellent");
        } else if (score >= 70) {
            System.out.println("Grade: B");
            System.out.println("Status: Very Good");
        } else if (score >= 60) {
            System.out.println("Grade: C");
            System.out.println("Status: Good");
        } else if (score >= 50) {
            System.out.println("Grade: D");
            System.out.println("Status: Pass");
        } else {
            System.out.println("Grade: F");
            System.out.println("Status: Fail");
        }

        input.close();
    }
}

