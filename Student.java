
import java.util.ArrayList;

public class Student {

    private String studentId;
    private String studentName;
    private ArrayList<Double> marks;

    public Student(String studentId, String studentName,
                   ArrayList<Double> marks) {

        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = new ArrayList<>(marks);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public ArrayList<Double> getMarks() {
        return new ArrayList<>(marks);
    }

    // Calculate average marks
    public double calculateAverage() {

        if (marks.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total / marks.size();
    }

    // Find highest marks
    public double getHighestMark() {

        if (marks.isEmpty()) {
            return 0;
        }

        double highest = marks.get(0);

        for (double mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    // Find lowest marks
    public double getLowestMark() {

        if (marks.isEmpty()) {
            return 0;
        }

        double lowest = marks.get(0);

        for (double mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    public void displayStudent() {

        System.out.println("-----------------------------------");
        System.out.println("Student ID   : " + studentId);
        System.out.println("Student Name : " + studentName);
        System.out.println("Subject Marks: " + marks);
        System.out.printf("Average      : %.2f%n", calculateAverage());
        System.out.printf("Highest Mark : %.2f%n", getHighestMark());
        System.out.printf("Lowest Mark  : %.2f%n", getLowestMark());
        System.out.println("-----------------------------------");
    }
}
