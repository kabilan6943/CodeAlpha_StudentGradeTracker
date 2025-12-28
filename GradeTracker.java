import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class GradeTracker {
    private List<Student> students;
    private Scanner scanner;

    public GradeTracker() {
        this.students = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    // --- Core Operations ---

    public void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        Student newStudent = new Student(name);

        System.out.print("How many grades to add for " + name + "? ");
        try {
            int numGrades = Integer.parseInt(scanner.nextLine());
            for (int i = 0; i < numGrades; i++) {
                System.out.print("Enter Grade #" + (i + 1) + " (0-100): ");
                double grade = Double.parseDouble(scanner.nextLine());
                newStudent.addGrade(grade);
            }
            students.add(newStudent);
            System.out.println("\n✅ Student " + name + " added successfully.");
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input. Please enter a number.");
        }
    }

    // --- Calculation Methods ---

    public double calculateOverallAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double totalSum = 0;
        int totalGradesCount = 0;

        for (Student student : students) {
            for (double grade : student.getGrades()) {
                totalSum += grade;
                totalGradesCount++;
            }
        }
        return totalGradesCount > 0 ? totalSum / totalGradesCount : 0.0;
    }

    public double getHighestScore() {
        if (students.isEmpty()) return 0.0;

        List<Double> allGrades = new ArrayList<>();
        for (Student student : students) {
            allGrades.addAll(student.getGrades());
        }

        return allGrades.isEmpty() ? 0.0 : Collections.max(allGrades);
    }

    public double getLowestScore() {
        if (students.isEmpty()) return 0.0;

        List<Double> allGrades = new ArrayList<>();
        for (Student student : students) {
            allGrades.addAll(student.getGrades());
        }

        return allGrades.isEmpty() ? 0.0 : Collections.min(allGrades);
    }

    // --- Reporting ---

    public void displaySummaryReport() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("           📊 STUDENT GRADE SUMMARY REPORT 📊");
        System.out.println("-".repeat(50));

        if (students.isEmpty()) {
            System.out.println("No students have been added yet.");
            return;
        }

        // 1. Student-by-Student Report
        for (Student student : students) {
            System.out.printf("  %-15s | Grades: %s | Average: %.2f\n",
                    student.getName(),
                    student.getGrades(),
                    student.calculateAverage());
        }
        System.out.println("-".repeat(50));

        // 2. Overall Statistics
        System.out.println("  SYSTEM-WIDE STATISTICS:");
        System.out.printf("  Overall Average Score: %.2f\n", calculateOverallAverage());
        System.out.printf("  Highest Single Score:  %.2f\n", getHighestScore());
        System.out.printf("  Lowest Single Score:   %.2f\n", getLowestScore());
        System.out.println("-".repeat(50));
    }

    // --- Menu and Main Loop ---

    public void displayMenu() {
        System.out.println("\n--- Student Grade Tracker ---");
        System.out.println("1. Add a New Student and Grades");
        System.out.println("2. Display Summary Report");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
    }

    public void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    displaySummaryReport();
                    break;
                case "3":
                    running = false;
                    System.out.println("\n👋 Thank you for using the Grade Tracker. Goodbye!");
                    break;
                default:
                    System.out.println("🚫 Invalid option. Please choose 1, 2, or 3.");
            }
        }
        scanner.close();
    }

    public static void main(String[] args) {
        
        new GradeTracker().run();
    }
}