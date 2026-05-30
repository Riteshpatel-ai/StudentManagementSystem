package org.sms;

import org.sms.model.Student;
import org.sms.service.StudentService;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ApplicationContext context;
        try {
            context = new ClassPathXmlApplicationContext("applicationContext.xml");
        } catch (CannotGetJdbcConnectionException ex) {
            System.err.println("Database connection failed. Check MySQL username/password and make sure studentdb exists.");
            System.err.println("If needed, create the database manually using database.sql.");
            return;
        } catch (Exception ex) {
            System.err.println("Application startup failed: " + ex.getMessage());
            return;
        }

        StudentService service = context.getBean("studentService", StudentService.class);
        JdbcTemplate jdbcTemplate = context.getBean("jdbcTemplate", JdbcTemplate.class);

        initializeDatabase(jdbcTemplate);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Student by ID");
            System.out.println("3. View All Students");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt(sc);

            switch (choice) {
                case 1:
                    addStudent(sc, service);
                    break;
                case 2:
                    viewStudent(sc, service);
                    break;
                case 3:
                    viewAllStudents(service);
                    break;
                case 4:
                    updateStudent(sc, service);
                    break;
                case 5:
                    deleteStudent(sc, service);
                    break;
                case 6:
                    System.out.println("Exiting... Bye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addStudent(Scanner sc, StudentService service) {
        System.out.print("Enter ID: ");
        int id = readInt(sc);
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        Student student = new Student(id, name, course, email);
        service.addStudent(student);
        System.out.println("Student added successfully.");
    }

    private static void viewStudent(Scanner sc, StudentService service) {
        System.out.print("Enter Student ID: ");
        int id = readInt(sc);
        Student student = service.getStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println(student);
    }

    private static void viewAllStudents(StudentService service) {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void updateStudent(Scanner sc, StudentService service) {
        System.out.print("Enter ID of student to update: ");
        int id = readInt(sc);

        Student existingStudent = service.getStudent(id);
        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Course: ");
        String course = sc.nextLine();
        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        Student student = new Student(id, name, course, email);
        service.updateStudent(student);
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent(Scanner sc, StudentService service) {
        System.out.print("Enter ID of student to delete: ");
        int id = readInt(sc);
        service.deleteStudent(id);
        System.out.println("Student deleted successfully.");
    }

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static void initializeDatabase(JdbcTemplate jdbcTemplate) {
        String createTableSql = """
                CREATE TABLE IF NOT EXISTS student (
                    id INT PRIMARY KEY,
                    name VARCHAR(100) NOT NULL,
                    course VARCHAR(100) NOT NULL,
                    email VARCHAR(100) NOT NULL
                )
                """;

        jdbcTemplate.execute(createTableSql);
    }
}
