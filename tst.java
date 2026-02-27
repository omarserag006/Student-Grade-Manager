import java.util.Scanner;
import java.util.ArrayList;

public class tst {
    private static Scanner scanner = new Scanner(System.in);
    private static Student student;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  STUDENT GRADE MANAGER");
        System.out.println("========================================\n");

    
        System.out.print("Enter student's name: ");
        String name = scanner.nextLine();
        student = new Student(name);

        
        int choice;
        do {
            displayMenu();
            choice = getIntInput("Enter your choice: ");
            handleMenuChoice(choice);
        } while (choice != 6);

        System.out.println("\nThank you for using Student Grade Manager. Goodbye!");
        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + "========================================");
        System.out.println("MAIN MENU");
        System.out.println("========================================");
        System.out.println("1. Add a new subject");
        System.out.println("2. View all subjects");
        System.out.println("3. View subjects arranged by grade");
        System.out.println("4. View pass/fail status");
        System.out.println("5. Calculate GPA");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }

    private static void handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                addSubject();
                break;
            case 2:
                viewAllSubjects();
                break;
            case 3:
                viewArrangedSubjects();
                break;
            case 4:
                viewPassFailStatus();
                break;
            case 5:
                System.out.println("GPA: " + student.calculateGPA());
                break;
            case 6:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    private static void addSubject() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("ADD NEW SUBJECT");
        System.out.println("-".repeat(50));

        System.out.print("Enter subject name: ");
        String subjectName = scanner.nextLine();

        int score = getIntInput("Enter score (0-100): ");
        while (score < 0 || score > 100) {
            System.out.println("Score must be between 0 and 100.");
            score = getIntInput("Enter score (0-100): ");
        }

        int creditHours = getIntInput("Enter credit hours: ");
        while (creditHours < 0) {
            System.out.println("Credit hours must be positive.");
            creditHours = getIntInput("Enter credit hours: ");
        }

        Subject subject = new Subject(subjectName, score, creditHours);
        student.addSubject(subject);

        System.out.println("\nSubject added successfully!");
        System.out.println(subject);

        System.out.print("\nAdd another subject? (y/n): ");
        String response = scanner.nextLine().toLowerCase();
        if (response.equals("y")) {
            addSubject();
        }
    } 

    private static void viewAllSubjects() {
        if (student.getNumberOfSubjects() == 0) {
            System.out.println("\nNo subjects added yet!");
            return;
        }
        student.displayAllSubjects();
    }

    private static void viewArrangedSubjects() {
        if (student.getNumberOfSubjects() == 0) {
            System.out.println("\nNo subjects added yet!");
            return;
        }
        student.displayArrangedSubjects();
    }

    private static void viewPassFailStatus() {
        if (student.getNumberOfSubjects() == 0) {
            System.out.println("\nNo subjects added yet!");
            return;
        }

        System.out.println("\n" + "=".repeat(50));
        System.out.println("PASS/FAIL STATUS");
        System.out.println("=".repeat(50));
        System.out.printf("Student: %s\n", student.getName());

        if (student.hasPassedAllSubjects()) {
            System.out.println("Overall Status: PASSED ALL SUBJECTS");
        } else {
            System.out.println("Overall Status: FAILED SOME SUBJECTS");
            System.out.println("\nFailed subjects:");
            ArrayList<Subject> failedSubjects = student.getFailedSubjects();
            for (Subject subject : failedSubjects) {
                System.out.printf("  - %s (Score: %d)\n", subject.getName(), subject.getScore());
            }
        }
        System.out.println("=".repeat(50));
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
     while (!scanner.hasNextInt()) {
        System.out.println("Invalid input");
        scanner.next(); 
}
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}
