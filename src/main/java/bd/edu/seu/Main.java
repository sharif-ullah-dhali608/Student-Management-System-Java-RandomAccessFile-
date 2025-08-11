package bd.edu.seu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        RandomAccessFile username_and_password = new RandomAccessFile("username_and_password.txt", "rw");
        RandomAccessFile studentInfoFile = new RandomAccessFile("studentInformation.txt", "rw");
        RandomAccessFile advisedCourseFile = new RandomAccessFile("advisedCourse.txt", "rw");

        AuthService authService = new AuthService(username_and_password);
        StudentService studentService = new StudentService(studentInfoFile);
        CourseService courseService = new CourseService(advisedCourseFile);

         while (!authService.login(scanner)) {
            System.out.println("Username or Password is incorrect!");
        }

         while (true) {
            System.out.println("\n1. All students information");
            System.out.println("2. Search students information");
            System.out.println("3. Add student information");
            System.out.println("4. Add student to courses");
            System.out.println("5. Search assigned courses with ID");
            System.out.println("6. Exit");
            System.out.print("Select an option: ");
            String selectedOption = scanner.nextLine();

            switch (selectedOption) {
                case "1":
                    studentService.allStudentInformation();
                    break;
                case "2":
                    studentService.searchStudentInformation(scanner);
                    break;
                case "3":
                    studentService.addStudentInformation(scanner);
                    break;
                case "4":
                    courseService.addCourse(scanner);
                    break;
                case "5":
                    courseService.findCourseWithID(scanner);
                    break;
                case "6":
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
