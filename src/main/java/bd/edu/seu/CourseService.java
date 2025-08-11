package bd.edu.seu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class CourseService {
    private RandomAccessFile advisedCourseFile;

    public CourseService(RandomAccessFile advisedCourseFile) {
        this.advisedCourseFile = advisedCourseFile;
    }

    public void addCourse(Scanner scanner) throws IOException {
        System.out.print("Enter a student ID: ");
        String id = scanner.nextLine();
        System.out.println("Enter course codes (space separated):");
        String courseLine = scanner.nextLine();
        String line = id + "-" + courseLine + "\n";
        advisedCourseFile.seek(advisedCourseFile.length());
        advisedCourseFile.writeBytes(line);
    }

    public void findCourseWithID(Scanner scanner) throws IOException {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Registered Courses: ");
        advisedCourseFile.seek(0);
        String line;
        while ((line = advisedCourseFile.readLine()) != null) {
            String[] lineArr = line.split("-");
            if (lineArr[0].equals(id)) {
                System.out.print(lineArr[1] + " ");
            }
        }
        System.out.println();
    }
}
