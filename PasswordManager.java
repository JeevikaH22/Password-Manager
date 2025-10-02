import java.io.*;
import java.util.*;

// Parent class (Base)
class PasswordManagerBase {
    protected static final String FILE_NAME = "passwords.csv";
    protected static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()";
    protected static final int MAX_LENGTH = 12;
    protected static Scanner scanner = new Scanner(System.in);

    // Generate random password
    protected String generatePassword() {
        Random random = new Random();
        StringBuilder password = new StringBuilder();
        for (int i = 0; i < MAX_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            password.append(CHARACTERS.charAt(index));
        }
        return password.toString();
    }

    // Option 1: Generate and Save
    protected void generateAndSavePassword() {
        String password = generatePassword();
        System.out.println("Generated Password: " + password);

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter App Name: ");
        String appName = scanner.nextLine();

        saveToFile(username, appName, password);
        System.out.println("Password saved successfully!");
    }

    // Option 2: Save Manual
    protected void saveManualPassword() {
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter App Name: ");
        String appName = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        saveToFile(username, appName, password);
        System.out.println("Password saved successfully!");
    }

    // Save to File
    protected void saveToFile(String username, String appName, String password) {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(username + "," + appName + "," + password + "\n");
        } catch (IOException e) {
            System.out.println("Error saving password: " + e.getMessage());
        }
    }

    // Option 3: View Passwords
    protected void viewSavedPasswords() {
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

    // Option 4: Delete Password
    protected void deletePassword() {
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
                        found = true; // Skip this line
                        continue;
                    }
                }
                writer.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error deleting password: " + e.getMessage());
            return;
        }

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

// Thread for viewing passwords
class ViewThread extends Thread {
    private PasswordManagerBase manager;
    ViewThread(PasswordManagerBase manager) {
        this.manager = manager;
    }
    public void run() {
        manager.viewSavedPasswords();
    }
}

// Thread for deleting passwords
class DeleteThread extends Thread {
    private PasswordManagerBase manager;
    DeleteThread(PasswordManagerBase manager) {
        this.manager = manager;
    }
    public void run() {
        manager.deletePassword();
    }
}

// Child Class (Main Program)
public class PasswordManager extends PasswordManagerBase {
    public static void main(String[] args) {
        PasswordManager manager = new PasswordManager();

        while (true) {
            System.out.println("\n===== Password Manager =====");
            System.out.println("1. Generate Random Password");
            System.out.println("2. Save Password Manually");
            System.out.println("3. View All Saved Passwords");
            System.out.println("4. Delete a Password");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    manager.generateAndSavePassword();
                    break;
                case 2:
                    manager.saveManualPassword();
                    break;
                case 3:
                    new ViewThread(manager).start(); // Multithreaded view
                    break;
                case 4:
                    new DeleteThread(manager).start(); // Multithreaded delete
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
