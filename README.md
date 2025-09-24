#  Project Overview

- The Password Manager is a beginner-friendly Java console application that helps users generate, store, view, and delete passwords in a simple and secure way.
It uses a CSV file for storage, making the project lightweight and easy to understand without requiring databases.

---

# Features

-  Generate random strong passwords (length 12 by default).
-  Store both manually entered and generated passwords.
-  Save credentials in a CSV file (passwords.csv).
-  View all saved passwords in a readable format.
-  Delete a specific password entry (by username and app name).
-  Simple menu-driven interface for easy use.

---
 
#  Technologies Used

- Language: Java (Core Java concepts only)
- File Handling: FileWriter, BufferedReader, PrintWriter
- Random Password Generation: Random class
- Input Handling: Scanner class

---
```
PasswordManager/
│
├── PasswordManager.java   # Main source code
├── passwords.csv          # File to store saved passwords
└── README.md              # Project documentation
```


