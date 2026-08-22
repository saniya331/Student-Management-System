import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Menu-driven console application for maintaining student records. */
public class StudentManagementSystem {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Student> STUDENTS = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("===================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("===================================");

        boolean running = true;
        while (running) {
            printMenu();
            switch (readMenuChoice()) {
                case 1 -> addStudent();
                case 2 -> viewStudent();
                case 3 -> searchStudents();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> displayAllStudents();
                case 0 -> {
                    running = false;
                    System.out.println("Thank you for using the Student Management System.");
                }
                default -> System.out.println("Invalid choice. Please select a number from 0 to 6.");
            }
        }
        SCANNER.close();
    }

    private static void printMenu() {
        System.out.println("\n1. Add student");
        System.out.println("2. View student details");
        System.out.println("3. Search for a student");
        System.out.println("4. Update student information");
        System.out.println("5. Delete student information");
        System.out.println("6. Display all student records");
        System.out.println("0. Exit");
    }

    private static int readMenuChoice() {
        return readInt("Enter your choice: ");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        String id = readRequiredText("Student ID: ");
        if (findStudentById(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }

        String name = readRequiredText("Name: ");
        int age = readAge("Age: ");
        String email = readEmail("Email: ");
        String course = readRequiredText("Course: ");
        STUDENTS.add(new Student(id, name, age, email, course));
        System.out.println("Student added successfully.");
    }

    private static void viewStudent() {
        System.out.println("\n--- View Student ---");
        Student student = findStudentById(readRequiredText("Enter student ID: "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        printStudent(student);
    }

    private static void searchStudents() {
        System.out.println("\n--- Search Students ---");
        String query = readRequiredText("Enter name or part of a name: ").toLowerCase();
        List<Student> matches = new ArrayList<>();
        for (Student student : STUDENTS) {
            if (student.getName().toLowerCase().contains(query)) {
                matches.add(student);
            }
        }

        if (matches.isEmpty()) {
            System.out.println("No matching students found.");
            return;
        }
        System.out.println("\nFound " + matches.size() + " student(s):");
        for (Student student : matches) {
            printStudent(student);
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        Student student = findStudentById(readRequiredText("Enter student ID: "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Press Enter to keep the existing value.");
        String name = readOptionalText("Name [" + student.getName() + "]: ");
        if (!name.isEmpty()) {
            student.setName(name);
        }

        String ageInput = readOptionalText("Age [" + student.getAge() + "]: ");
        if (!ageInput.isEmpty()) {
            student.setAge(parseValidAge(ageInput));
        }

        String email = readOptionalText("Email [" + student.getEmail() + "]: ");
        if (!email.isEmpty()) {
            while (!isValidEmail(email)) {
                System.out.println("Please enter a valid email address.");
                email = readOptionalText("Email [" + student.getEmail() + "]: ");
                if (email.isEmpty()) {
                    break;
                }
            }
            if (!email.isEmpty()) {
                student.setEmail(email);
            }
        }

        String course = readOptionalText("Course [" + student.getCourse() + "]: ");
        if (!course.isEmpty()) {
            student.setCourse(course);
        }
        System.out.println("Student information updated successfully.");
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        Student student = findStudentById(readRequiredText("Enter student ID: "));
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Delete " + student.getName() + "? (yes/no): ");
        if (SCANNER.nextLine().trim().equalsIgnoreCase("yes")) {
            STUDENTS.remove(student);
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    private static void displayAllStudents() {
        System.out.println("\n--- All Student Records ---");
        if (STUDENTS.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        for (Student student : STUDENTS) {
            printStudent(student);
        }
        System.out.println("Total students: " + STUDENTS.size());
    }

    private static Student findStudentById(String id) {
        for (Student student : STUDENTS) {
            if (student.getId().equalsIgnoreCase(id)) {
                return student;
            }
        }
        return null;
    }

    private static void printStudent(Student student) {
        System.out.println("------------------------------");
        System.out.println(student);
        System.out.println("------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            String input = readOptionalText(prompt);
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static int readAge(String prompt) {
        return parseValidAge(readOptionalText(prompt));
    }

    private static int parseValidAge(String input) {
        while (true) {
            try {
                int age = Integer.parseInt(input);
                if (age >= 1 && age <= 150) {
                    return age;
                }
            } catch (NumberFormatException exception) {
                // Ask again below.
            }
            System.out.println("Age must be a whole number from 1 to 150.");
            input = readOptionalText("Age: ");
        }
    }

    private static String readRequiredText(String prompt) {
        String value;
        do {
            value = readOptionalText(prompt);
            if (value.isEmpty()) {
                System.out.println("This field cannot be empty.");
            }
        } while (value.isEmpty());
        return value;
    }

    private static String readOptionalText(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static String readEmail(String prompt) {
        String email;
        do {
            email = readRequiredText(prompt);
            if (!isValidEmail(email)) {
                System.out.println("Please enter a valid email address.");
            }
        } while (!isValidEmail(email));
        return email;
    }

    private static boolean isValidEmail(String email) {
        return email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
    }
}

