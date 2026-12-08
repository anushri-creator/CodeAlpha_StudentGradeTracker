
import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;

public class GradeManager {

    private ArrayList<Student> students;
    private final String FILE_NAME = "students.txt";

    public GradeManager() {

        students = new ArrayList<>();
        loadStudents();
    }

    // Add a new student
    public boolean addStudent(Student student) {

        if (findStudent(student.getStudentId()) != null) {
            return false;
        }

        students.add(student);
        saveStudents();

        return true;
    }

    // Search student using ID
    public Student findStudent(String studentId) {

        for (Student student : students) {

            if (student.getStudentId().equalsIgnoreCase(studentId)) {
                return student;
            }
        }

        return null;
    }

    // Return all students
    public ArrayList<Student> getAllStudents() {

        return new ArrayList<>(students);
    }

    // Display all student records
    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println("\nNo student records available.");
            return;
        }

        System.out.println("\n========== STUDENT REPORT ==========");

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Save records into a text file
    public void saveStudents() {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Paths.get(FILE_NAME),
                StandardCharsets.UTF_8)) {

            for (Student student : students) {

                StringBuilder markData = new StringBuilder();

                for (double mark : student.getMarks()) {

                    if (markData.length() > 0) {
                        markData.append(",");
                    }

                    markData.append(mark);
                }

                String record = student.getStudentId() + "|"
                        + student.getStudentName() + "|"
                        + markData;

                writer.write(record);
                writer.newLine();
            }

            System.out.println("Student records saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    // Load previously saved records
    public void loadStudents() {

        Path filePath = Paths.get(FILE_NAME);

        if (!Files.exists(filePath)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(
                filePath, StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] parts = line.split("\\|", -1);

                    if (parts.length != 3
                            || parts[0].isBlank()
                            || parts[1].isBlank()
                            || parts[2].isBlank()) {
                        continue;
                    }

                    ArrayList<Double> marks = new ArrayList<>();

                    String[] savedMarks = parts[2].split(",");

                    for (String mark : savedMarks) {

                        double value = Double.parseDouble(mark);

                        if (!Double.isFinite(value)
                                || value < 0 || value > 100) {
                            throw new NumberFormatException();
                        }

                        marks.add(value);
                    }

                    if (!marks.isEmpty()
                            && findStudent(parts[0]) == null) {

                        students.add(new Student(
                                parts[0], parts[1], marks
                        ));
                    }

                } catch (RuntimeException e) {

                    System.out.println("Skipping invalid record: " + line);
                }
            }

        } catch (IOException e) {

            System.out.println("Error loading records: " + e.getMessage());
        }
    }
}
