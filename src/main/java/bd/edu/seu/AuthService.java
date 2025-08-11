package bd.edu.seu;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Scanner;

public class AuthService {
    private RandomAccessFile credentialsFile;

    public AuthService(RandomAccessFile credentialsFile) {
        this.credentialsFile = credentialsFile;
    }



    public boolean login(Scanner scanner) throws IOException {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        credentialsFile.seek(0);
        String line;
        while ((line = credentialsFile.readLine()) != null) {
            String[] tempArr = line.split(" ");
            if (tempArr[0].equals(username) && tempArr[1].equals(password)) {
                return true;
            }
        }
        credentialsFile.seek(0);
        return false;
    }
}
