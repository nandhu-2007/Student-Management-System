Student Management System
Project Description

The Student Management System is a simple Java console-based application developed using Object-Oriented Programming (OOP).

It helps users manage student information, add grades, search for students, and generate student reports.

Features
Enrol Student – Add a new student with ID and name.
Add Grade – Add or update a student's grade.
Search Student – Search for a student using their ID.
Student Report – Display all student details and grades.
Save Data – Save student information into a text file.
Load Data – Load previously saved student information.
Exit – Save data and close the application.
Technologies Used
Java
Object-Oriented Programming
ArrayList
Scanner
File Handling
Class Structure

The application contains the following classes:

Student: An abstract class that stores student ID, name, and grade. It contains an abstract display() method.
RegularStudent: Inherits the Student class and implements the display() method.
Main: Contains the main method, menu, and methods for enrolment, grading, searching, reporting, and file handling.
OOP Concepts Used
Abstraction: Student is an abstract class.
Inheritance: RegularStudent inherits from Student.
Polymorphism: The display() method is implemented in RegularStudent.
Encapsulation: Student information is managed through class objects.
How to Run the Project
Install Java JDK.
Open the project in IntelliJ IDEA, Eclipse, or VS Code.
Create a file named Main.java.
Copy the project code into the file.
Compile the program:
bash
javac Main.java

Run the program:
bash
java Main

Data Storage

Student information is stored in a file named students.txt.

The application reads saved student information when it starts and writes updated information when the user selects Save Data or Exit.

Conclusion

This project demonstrates basic Java programming, object-oriented concepts, menu-driven programming, and file handling. It provides a simple way to manage student records.
