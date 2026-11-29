# Student Performance & Analytics System

A Core Java-based application designed to manage student academic records, track attendance, calculate grades, and generate performance analytics through a simple interactive console interface.

## Overview

The Student Performance & Analytics System simplifies student record management by providing essential operations such as adding, searching, updating, deleting, and viewing student information.

The application also generates useful academic insights, including average marks, grade distribution, attendance eligibility, and top-performing students.

## Key Features

- **Student Management:** Add, view, update, search, and delete student records.
- **Automatic Grade Calculation:** Assign grades based on student marks.
- **Attendance Monitoring:** Identify students with attendance below 75%.
- **Performance Analytics:** Calculate class average and grade distribution.
- **Top Performer Identification:** Find the student with the highest marks.
- **CSV Data Persistence:** Save records and retrieve them after restarting the application.
- **CSV Report Export:** Generate downloadable student performance reports.
- **Input Validation:** Validate student details and handle invalid inputs.

## Technologies Used

- Java 8+
- Object-Oriented Programming (OOP)
- Java Collections Framework
- ArrayList, List, Map and LinkedHashMap
- Java Stream API
- File Handling and Java NIO
- Exception Handling
- CSV File Processing

## Project Structure

```text
Student-Performance-Analytics-System/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── studentanalytics/
│                   ├── Main.java
│                   ├── Student.java
│                   ├── StudentService.java
│                   └── StudentRepository.java
│
├── data/
├── reports/
├── .gitignore
└── README.md
```

## Application Architecture

**1. Student.java**

Represents student information and handles grade calculation, attendance validation, and data representation.

**2. StudentService.java**

Contains the main business logic, including CRUD operations, searching, sorting, and performance analytics.

**3. StudentRepository.java**

Handles CSV file operations, including loading and saving student records.

**4. Main.java**

Provides the interactive menu-driven interface and connects user input with application functionality.

## How to Run the Project

### Prerequisites

- Install JDK 8 or later.
- Configure Java in your system PATH.
- Clone or download this repository.

### Compile the application

```bash
javac -d out src/main/java/com/studentanalytics/*.java
```

### Run the application

```bash
java -cp out com.studentanalytics.Main
```

## Performance Analytics

The application provides:

- Total number of students
- Average marks of the class
- Grade distribution
- Students below the attendance threshold
- Highest-scoring student

## Data Storage

Student records are stored in a CSV file:

`data/students.csv`

Exported reports are saved in:

`reports/student-report.csv`

The application automatically creates the required directories when saving records or exporting reports.

## Future Enhancements

- Database integration using JDBC and MySQL.
- Graphical User Interface using Java Swing or JavaFX.
- Unit testing using JUnit.
- User authentication and role-based access.
- Advanced academic performance reports.

## Learning Outcomes

This project demonstrates practical application of Core Java concepts, object-oriented programming, collections, file handling, exception handling, and data processing.

---

**Project:** Student Performance & Analytics System  
**Category:** Core Java Application  
**Language:** Java  
**Application Type:** Console-Based

