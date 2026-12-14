# Assignment 1: Student Management System

## Project Overview
This is a simple Java console program for managing students and a course. I made it to practice basic Object-Oriented Programming (OOP) concepts like classes, private fields, constructors, getters and setters, and working with arrays of objects.

## Classes Description
- **`Student` (`src/Student.java`)**: Stores information about one student (`name`, `id`, `major`, `gpa`, and `credits`). It has a constructor, getters and setters, methods to add credits (`addCredits`), update GPA (`updateGPA`), check honors status (`isHonors`), and `toString()` to print student details.
- **`Course` (`src/Course.java`)**: Stores `courseName`, `teacher`, and an array of `Student` objects (`students`). It has methods to add a student to the array (`addStudent`), calculate the average GPA (`courseAverageGPA`), find the student with the most credits (`highestCreditStudent`), and `toString()`.
- **`Main` (`src/Main.java`)**: Creates five students and one course, updates their GPA and credits, adds them to the course, and prints the results. It also has static methods to process an array of students (`getTopStudent`, `CountHonors`, and `totыalCredits`).


![Program Output](docs/screenshots/output.png)

## How to Compile and Run
You can run `Main.java` directly in IntelliJ IDEA, or open the terminal in the `src` folder and run:
```bash
javac *.java
java Main
```

## Reflection:
This assignment helped me understand how to organize code using classes and objects in Java. At first it was a little unclear how the Course class stores array Student objects and how the Basic static methods work with arrays. I had to fix a few small bugs with array loops and indexes, and step-by-step testing helped me see how it worked. Setting up Git and uploading a project from IntelliJ IDEA to GitHub was also difficult for me, but somehow I managed it thanks to my friends and it took me a long time to understand the topic and structure of the code, but in the end I did it.