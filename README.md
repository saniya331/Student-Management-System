Student Management System

A simple console-based Java application for managing student records. It demonstrates object-oriented programming, collections, loops, conditional statements, input validation, and exception handling.

## Features

- Add a student (ID, name, age, email, course)
- View an individual student by ID
- Search students by name
- Update any stored student field
- Delete a student record
- Display all student records

## Requirements

- Java 17 or later (Java 11 also works)

## Run the application

From the project directory, run:

```powershell
javac -d out src\Student.java src\StudentManagementSystem.java
java -cp out StudentManagementSystem
```

## Suggested screenshots for submission

Run the application and capture:

1. The main menu  [Menu](image.png)
2. Adding a student and displaying the resulting record.
3. Searching, updating, or deleting a student.
![add student and view details](image-1.png)
![search and exit](image-2.png)
![update and display all records](image-3.png)
![deleting student](image-4.png)


## Project description

The Student Management System is a menu-driven Java console program that keeps student records in an `ArrayList`. Each student is represented by a `Student` object. The application uses methods for each menu action, validates user input, prevents duplicate student IDs, and handles invalid numeric input without terminating unexpectedly.

## GitHub submission

Create a GitHub repository, commit these files, and submit its repository URL. For example:

```powershell
git init
git add README.md src
git commit -m "Add student management system"
git branch -M main
git remote add origin https://github.com/saniya331/student-management-system.git
git push -u origin main
```