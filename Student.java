import java.util.ArrayList;
import java.util.List;

public class Student {
    private String name;
    private List<Double> grades;

    // Constructor
    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return grades;
    }

    // Method to add a grade
    public void addGrade(double grade) {
        if (grade >= 0 && grade <= 100) { // Simple validation
            grades.add(grade);
        } else {
            System.out.println("Invalid grade. Grade must be between 0 and 100.");
        }
    }

    // --- Calculation Methods for a Single Student ---

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
}
