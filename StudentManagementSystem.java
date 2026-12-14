import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A simple console-based Student Management System.
 * Features: add, view, search, update, and delete student records.
 */
public class StudentManagementSystem {

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    static class Student {
        private final int id;
        private String name;
        private String course;
        private double marks;

        Student(int id, String name, String course, double marks) {
            this.id = id;
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        int getId() { return id; }
        String getName() { return name; }
        String getCourse() { return course; }
        double getMarks() { return marks; }

        void update(String name, String course, double marks) {
            this.name = name;
            this.course = course;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return String.format("ID: %d | Name: %s | Course: %s | Marks: %.2f",
                    id, name, course, marks);
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = readInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 0 -> System.out.println("Thank you for using the system.");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = readInt();

        if (findStudent(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter course: ");
        String course = scanner.nextLine().trim();
        System.out.print("Enter marks (0-100): ");
        double marks = readDouble();

        if (name.isEmpty() || course.isEmpty() || marks < 0 || marks > 100) {
            System.out.println("Invalid details. Please check your input.");
            return;
        }

        students.add(new Student(id, name, course, marks));
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        System.out.print("Enter student ID to search: ");
        Student student = findStudent(readInt());
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        Student student = findStudent(readInt());

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter new course: ");
        String course = scanner.nextLine().trim();
        System.out.print("Enter new marks (0-100): ");
        double marks = readDouble();

        if (name.isEmpty() || course.isEmpty() || marks < 0 || marks > 100) {
            System.out.println("Invalid details. Update cancelled.");
            return;
        }

        student.update(name, course, marks);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        Student student = findStudent(readInt());

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully.");
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) return student;
        }
        return null;
    }

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid whole number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
