import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student Details
        System.out.println("========================================");
        System.out.println("   STUDENT RESULT MANAGEMENT SYSTEM");
        System.out.println("========================================");

        // Input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();

        // Fixed Marks
        int cloudComputing = 45;
        int androidApplication = 42;
        int advancedJava = 44;
        int industrialManagement = 40;
        int majorProject = 48;

        // Total Calculation
        int total = cloudComputing
                + androidApplication
                + advancedJava
                + industrialManagement
                + majorProject;

        // Percentage Calculation
        double percentage = (total / 250.0) * 100;

        // Grade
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
            grade = "Fail";
        }

        // Output
        System.out.println("\n========================================");
        System.out.println("            STUDENT RESULT");
        System.out.println("========================================");

        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNumber);

        System.out.println("----------------------------------------");

        System.out.println("Cloud Computing : 45/50");
        System.out.println("Android Application : 42/50");
        System.out.println("Advanced Java : 44/50");
        System.out.println("Industrial Management and Entrepreneurship : 40/50");
        System.out.println("Major Project : 48/50");

        System.out.println("----------------------------------------");

        System.out.println("Total Marks : " + total + "/250");
        System.out.printf("Percentage : %.2f%%\n", percentage);
        System.out.println("Grade : " + grade);

        System.out.println("========================================");

        sc.close();
    }
}