package bd.edu.seu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class StudentService {
    private RandomAccessFile studentInfoFile;

    public StudentService(RandomAccessFile studentInfoFile) {
        this.studentInfoFile = studentInfoFile;
    }

    public void allStudentInformation() throws IOException {
        studentInfoFile.seek(0);
        String line;
        while ((line = studentInfoFile.readLine()) != null) {
            String[] lineArr = line.split(", ");
            System.out.println("......................");
            System.out.println("ID: " + lineArr[0]);
            System.out.println("Name: " + lineArr[1]);
            System.out.println("Program: " + lineArr[2]);
            System.out.println("Batch: " + lineArr[3]);
            System.out.println("CGPA: " + lineArr[4]);
            System.out.println("......................");
        }
    }

    public void searchStudentInformation(Scanner scanner) throws IOException {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        studentInfoFile.seek(0);
        String line;
        System.out.println(".......Search Result........");
        while ((line = studentInfoFile.readLine()) != null) {
            String[] lineArr = line.split(", ");
            if (lineArr[0].equals(id)) {
                System.out.println("ID: " + lineArr[0]);
                System.out.println("Name: " + lineArr[1]);
                System.out.println("Program: " + lineArr[2]);
                System.out.println("Batch: " + lineArr[3]);
                System.out.println("CGPA: " + lineArr[4]);
                System.out.println("......................");
            }
        }
    }

    public void addStudentInformation(Scanner scanner) throws IOException {
        studentInfoFile.seek(studentInfoFile.length());
        System.out.println("Enter Student ID, Name, Program, Batch, and CGPA (comma separated):");
        String line = scanner.nextLine();
        if (line.equalsIgnoreCase("exit")) {
            return;
        }
        studentInfoFile.writeBytes(line + "\n");
    }
}
