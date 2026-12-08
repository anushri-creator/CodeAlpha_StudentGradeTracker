
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final GradeManager manager = new GradeManager();

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("======================================");
        System.out.println("Welcome to Student Grade Management!");

        boolean running = true;

        while (running) {

            System.out.println("\n============== MAIN MENU ==============");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Save Student Records");
            System.out.println("5. Exit");
            System.out.println("=======================================");

            int choice = readInteger("Enter your choice: ", 1, 5);

            switch (choice) {

                case 1:
                    addNewStudent();
                    break;

                case 2:
                    manager.displayAllStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    manager.saveStudents();
                    break;

                case 5:
                    manager.saveStudents();
                    System.out.println("\nThank you for using Student Grade Tracker!");
                    running = false;
                    break;
            }
        }

        scanner.close();
    }

    // Add a new student
    private static void addNewStudent() {

        System.out.println("\n---------- ADD NEW STUDENT ----------");

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty() || id.contains("|")) {
            System.out.println("Invalid Student ID.");
            return;
        }

        if (manager.findStudent(id) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty() || name.contains("|")) {
            System.out.println("Invalid Student Name.");
            return;
        }

        int subjectCount = readInteger(
                "Enter number of subjects: ", 1, 20
        );

        ArrayList<Double> marks = new ArrayList<>();

        for (int i = 1; i <= subjectCount; i++) {

            double mark = readDouble(
                    "Enter marks for Subject " + i + " (0-100): "
            );

            marks.add(mark);
        }

        Student student = new Student(id, name, marks);

        if (manager.addStudent(student)) {

            System.out.println("\nStudent added successfully!");

            student.displayStudent();

        } else {

            System.out.println("Unable to add student.");
        }
    }

    // Search for a student
    private static void searchStudent() {

        System.out.println("\n---------- SEARCH STUDENT ----------");

        System.out.print("Enter Student ID: ");

        String id = scanner.nextLine().trim();

        Student student = manager.findStudent(id);

        if (student != null) {

            System.out.println("\nStudent record found!");

            student.displayStudent();

        } else {

            System.out.println("\nNo student found with ID: " + id);
        }
    }

    // Read a valid integer
    private static int readInteger(
            String message, int minimum, int maximum) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                int number = Integer.parseInt(input);

                if (number >= minimum && number <= maximum) {
                    return number;
                }

                System.out.println(
                        "Enter a number between "
                                + minimum + " and " + maximum
                );

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    // Read valid marks
    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                double number = Double.parseDouble(input);

                if (Double.isFinite(number)
                        && number >= 0 && number <= 100) {

                    return number;
                }

                System.out.println("Marks must be between 0 and 100.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter valid numeric marks.");
            }
        }
    }
}
