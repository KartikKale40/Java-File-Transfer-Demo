# File Transfer Demo

## Overview

**File Transfer Demo** is a Java Swing-based desktop application that demonstrates file transfer operations through a graphical user interface (GUI). The application enables users to select a source file, choose a destination directory, and transfer the file while displaying the transfer progress.

The project demonstrates the practical implementation of Java Swing components, file handling using Java I/O streams, multithreading, event-driven programming, and layout management.

---

## Features

- Graphical User Interface (GUI) using Java Swing
- Source file selection using `JFileChooser`
- Destination directory selection
- File transfer using `FileInputStream` and `FileOutputStream`
- Real-time progress tracking using `JProgressBar`
- Reset functionality to clear all input fields
- Success and error notifications using `JOptionPane`
- Automatic creation of destination directory if it does not exist
- Multithreaded file transfer to keep the user interface responsive

---

## Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Java Swing | GUI Development |
| Java AWT | Window Components and Layout Management |
| Java IO | File Handling |
| GridBagLayout | Component Layout Management |
| Thread | Background File Transfer |
| JOptionPane | User Notifications |

---

## System Requirements

- Java Development Kit (JDK 8 or above)
- Any Java IDE (Eclipse, IntelliJ IDEA, NetBeans, VS Code)

---

## Project Structure

```
Java-File-Transfer-Demo/
│
├── FileTransferDemo.java
├── README.md
└── screenshots/
    ├── Initial_State.png
    ├── Selecting_Src_File.png
    ├── Src_File.png
    ├── Selecting_Destn_File.png
    ├── Destn_File.png
    ├── Progressbar.png
    ├── success_msg.png
    ├── Empty_File_path.png
    └── Error_msg.png

---

## Working

1. Launch the application.
2. Select the source file using the **Source File** button.
3. Select the destination folder using the **Destination** button.
4. Click the **Transfer** button.
5. The selected file is copied to the destination directory.
6. The progress bar displays the transfer progress.
7. A confirmation message is displayed after successful completion.
8. The **Reset** button clears all selected paths and resets the progress bar.

---

## Core Concepts Implemented

- Java Swing GUI Programming
- Event-Driven Programming
- File Handling using Java I/O Streams
- Multithreading
- Progress Bar Implementation
- Exception Handling
- Layout Management using GridBagLayout

---

## How to Run

### Clone Repository

```bash
git clone https://github.com/your-username/Java-File-Transfer-Demo.git
```

### Navigate to Project Directory

```bash
cd Java-File-Transfer-Demo
```

### Compile

```bash
javac FileTransferDemo.java
```

### Execute

```bash
java FileTransferDemo
```

---

## Application Workflow

```
User
   │
   ▼
Select Source File
   │
   ▼
Select Destination Folder
   │
   ▼
Click Transfer
   │
   ▼
Read Source File
   │
   ▼
Write to Destination
   │
   ▼
Update Progress Bar
   │
   ▼
Display Success/Error Message
```

---

## Current Implementation

| Module | Status |
|--------|--------|
| GUI Design | ✅ Completed |
| File Selection | ✅ Completed |
| Destination Selection | ✅ Completed |
| File Transfer | ✅ Completed |
| Progress Monitoring | ✅ Completed |
| Exception Handling | ✅ Completed |
| Reset Functionality | ✅ Completed |

---

## Future Enhancements

- Multiple file transfer support
- Drag-and-drop functionality
- Pause and resume transfer
- File overwrite confirmation
- Transfer speed monitoring
- Estimated remaining time
- Cross-platform path handling
- Enhanced user interface

---

## 📸 Screenshots

The following screenshots demonstrate the workflow of the application.

### 1. Initial State

![Initial State](screenshots/Initial_State.png)

---

### 2. Selecting Source File

![Selecting Source File](screenshots/Selecting_Src_File.png)

---

### 3. Source File Selected

![Source File Selected](screenshots/Src_File.png)

---

### 4. Selecting Destination Folder

![Selecting Destination Folder](screenshots/Selecting_Destn_File.png)

---

### 5. Destination Folder Selected

![Destination Folder Selected](screenshots/Destn_File.png)

---

### 6. File Transfer Progress

![Progress Bar](screenshots/Progressbar.png)

---

### 7. Successful File Transfer

![Success Message](screenshots/success_msg.png)

---

### 8. Empty File Path Validation

![Empty File Path](screenshots/Empty_File_path.png)

---

### 9. Error Message

![Error Message](screenshots/Error_msg.png)
---

## Author

**Kartik Kale**
Computer Engineering Student

---

## License

This project is intended for educational and learning purposes.