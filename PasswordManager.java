import java.io.*;
import java.util.*;

public class PasswordManager {

    private static final String FILE_NAME = "passwords.csv";
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
    private static final int MAX_LENGTH = 12;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Password Manager =====");
            System.out.println("1. Generate Random Password");
            System.out.println("2. Save Password Manually");
            System.out.println("3. View All Saved Passwords");
            System.out.println("4. Delete a Password");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    generateAndSavePassword();
                    break;
                case 2:
                    saveManualPassword();
                    break;
                case 3:
                    viewSavedPasswords();
                    break;
                case 4:
                    deletePassword();
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // Feature 1: Generate random password
    private static String generatePassword() {
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < MAX_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            password.append(CHARACTERS.charAt(index));
        }
        return password.toString();
    }

    // Option 1: Generate password and save to file
    private static void generateAndSavePassword() {
        String password = generatePassword();
        System.out.println("Generated Password: " + password);

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter App Name: ");
        String appName = scanner.nextLine();

        saveToFile(username, appName, password);
        System.out.println("Password saved successfully!");
    }

    // Option 2: Manually enter password
    private static void saveManualPassword() {
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter App Name: ");
        String appName = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        saveToFile(username, appName, password);
        System.out.println("Password saved successfully!");
    }

    // Save data to CSV file
    private static void saveToFile(String username, String appName, String password) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(username + "," + appName + "," + password + "\n");
        } catch (IOException e) {
            System.out.println("Error saving password: " + e.getMessage());
        }
    }

    // Option 3: View saved passwords
    private static void viewSavedPasswords() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n=== Saved Passwords ===");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    System.out.println("Username: " + parts[0] +
                                       " | App: " + parts[1] +
                                       " | Password: " + parts[2]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("No saved passwords found.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Option 4: Delete password
    private static void deletePassword() {
        System.out.print("Enter Username of the password to delete: ");
        String username = scanner.nextLine();
        System.out.print("Enter App Name of the password to delete: ");
        String appName = scanner.nextLine();

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.csv");

        boolean found = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             PrintWriter writer = new PrintWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String fileUsername = parts[0];
                    String fileAppName = parts[1];

                    if (fileUsername.equals(username) && fileAppName.equals(appName)) {
                        found = true; // Skip writing this line (deleting it)
                        continue;
                    }
                }
                writer.println(line); // Write other lines
            }
        } catch (IOException e) {
            System.out.println("Error deleting password: " + e.getMessage());
            return;
        }

        // Replace old file with new one
        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
        }

        if (found) {
            System.out.println("Password deleted successfully!");
        } else {
            System.out.println("No matching entry found.");
        }
    }
}
