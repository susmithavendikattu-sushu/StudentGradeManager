import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class GradeManager {

    static final int SUBJECTS = 5;

    // Student class
    static class Student {
        private final String name;
        private final int rollNumber;
        private final int[] marks;

        Student(String name, int rollNumber, int[] marks) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.marks = marks.clone();
        }

        String getName() {
            return name;
        }

        int getRollNumber() {
            return rollNumber;
        }

        // Calculate total marks
        int total() {
            int sum = 0;
            for (int mark : marks) {
                sum += mark;
            }
            return sum;
        }

        // Calculate percentage
        double percentage() {
            return total() / 5.0;
        }

        // Calculate grade
        String grade() {
            double p = percentage();

            if (p >= 90) {
                return "A";
            } else if (p >= 75) {
                return "B";
            } else if (p >= 60) {
                return "C";
            } else if (p >= 40) {
                return "D";
            } else {
                return "F";
            }
        }
    }

    // Read and validate integer input
    static int readInt(Scanner in, String prompt,
                       int min, int max) {

        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();

            try {
                int number = Integer.parseInt(line);

                if (number < min || number > max) {
                    System.out.println(
                        "Enter a number between " + min
                        + " and " + max + ".");
                } else {
                    return number;
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input. Enter a whole number.");
            }
        }
    }

    // Read student name
    static String readName(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = in.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }

    // Print one student record
    static void printStudentRow(Student student) {
        System.out.printf("%-8d %-24s %-8d %-12.2f %-6s%n",
            student.getRollNumber(),
            student.getName(),
            student.total(),
            student.percentage(),
            student.grade());
    }

    // Display student report
    static void printReport(List<Student> students) {
        System.out.println();
        System.out.println(
            "========== STUDENT GRADE REPORT ==========");

        System.out.printf("%-8s %-24s %-8s %-12s %-6s%n",
            "Roll", "Name", "Total", "Percentage", "Grade");

        System.out.println(
            "----------------------------------------------------------");

        for (Student student : students) {
            printStudentRow(student);
        }

        System.out.println(
            "==========================================================");
    }

    // Find class topper
    static void printTopper(List<Student> students) {
        Student topper = students.get(0);

        for (Student student : students) {
            if (student.total() > topper.total()) {
                topper = student;
            }
        }

        System.out.println("\n========== CLASS TOPPER ==========");
        System.out.println("Name: " + topper.getName());
        System.out.println("Roll Number: " + topper.getRollNumber());
        System.out.println("Total: " + topper.total() + " / 500");

        System.out.printf("Percentage: %.2f%%%n",
            topper.percentage());

        System.out.println("Grade: " + topper.grade());
    }

    // Search student using roll number
    static void searchStudent(List<Student> students,
                              int rollNumber) {

        for (Student student : students) {

            if (student.getRollNumber() == rollNumber) {
                System.out.println("\nStudent found:");

                System.out.printf(
                    "%-8s %-24s %-8s %-12s %-6s%n",
                    "Roll", "Name", "Total",
                    "Percentage", "Grade");

                printStudentRow(student);
                return;
            }
        }

        System.out.println(
            "No student found with roll number "
            + rollNumber + ".");
    }

    // Main method
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        List<Student> students = new ArrayList<>();
        Set<Integer> usedRollNumbers = new HashSet<>();

        int count = readInt(
            in, "How many students? ", 1, 100);

        for (int i = 1; i <= count; i++) {

            System.out.println("\nStudent " + i);

            String name = readName(
                in, "Enter student name: ");

            int roll;

            while (true) {
                roll = readInt(
                    in, "Enter roll number: ", 1, 99999);

                if (usedRollNumbers.contains(roll)) {
                    System.out.println(
                        "Duplicate roll number. Enter another.");
                } else {
                    usedRollNumbers.add(roll);
                    break;
                }
            }

            int[] marks = new int[SUBJECTS];

            for (int j = 0; j < SUBJECTS; j++) {
                marks[j] = readInt(
                    in,
                    "Enter marks for subject "
                    + (j + 1) + " (0-100): ",
                    0, 100);
            }

            students.add(
                new Student(name, roll, marks));
        }

        // Display report
        printReport(students);

        // Display topper
        printTopper(students);

        // Search student
        while (true) {

            int searchRoll = readInt(
                in,
                "\nEnter roll number to search (0 to exit): ",
                0, 99999);

            if (searchRoll == 0) {
                break;
            }

            searchStudent(students, searchRoll);
        }

        System.out.println(
            "\nThank you for using Student Grade Manager!");

        in.close();
    }
}