package com.studentanalytics;

import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    private static final Scanner IN = new Scanner(System.in);
    private static StudentService service;

    public static void main(String[] args) {
        try {
            service = new StudentService(new StudentRepository(Paths.get("data", "students.csv")));
            System.out.println("Student Performance & Analytics System");
            System.out.println("Loaded " + service.all().size() + " student record(s).");
            runMenu();
        } catch (IOException ex) {
            System.err.println("Could not initialize application: " + ex.getMessage());
        }
    }

    private static void runMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n1 Add student  2 View all  3 Search  4 Update");
            System.out.println("5 Delete       6 Analytics 7 Export report 0 Exit");
            System.out.print("Choose: ");
            String choice = IN.nextLine().trim();
            try {
                switch (choice) {
                    case "1": add(); break;
                    case "2": printStudents(service.all()); break;
                    case "3": search(); break;
                    case "4": update(); break;
                    case "5": delete(); break;
                    case "6": analytics(); break;
                    case "7":
                        service.exportCsv(Paths.get("reports", "student-report.csv"));
                        System.out.println("Report exported to reports/student-report.csv");
                        break;
                    case "0": running = false; System.out.println("Goodbye."); break;
                    default: System.out.println("Choose a listed option.");
                }
            } catch (IllegalArgumentException | NoSuchElementException ex) {
                System.out.println("Input error: " + ex.getMessage());
            } catch (IOException ex) {
                System.out.println("Storage error: " + ex.getMessage());
            }
        }
    }

    private static void add() throws IOException {
        int id = readInt("ID: ");
        String name = readText("Name: ");
        String course = readText("Course: ");
        double marks = readDouble("Marks (0-100): ");
        double attendance = readDouble("Attendance % (0-100): ");
        service.add(new Student(id, name, course, marks, attendance));
        System.out.println("Record saved.");
    }
    private static void update() throws IOException {
        int id = readInt("ID to update: ");
        String name = readText("New name: ");
        String course = readText("New course: ");
        double marks = readDouble("New marks: ");
        double attendance = readDouble("New attendance %: ");
        service.update(id, name, course, marks, attendance);
        System.out.println("Record updated.");
    }
    private static void delete() throws IOException {
        service.delete(readInt("ID to delete: "));
        System.out.println("Record deleted.");
    }
    private static void search() {
        printStudents(service.search(readText("Search name, course or ID: ")));
    }
    private static void analytics() {
        System.out.printf("Students: %d%nAverage marks: %.2f%nBelow 75%% attendance: %d%n",
                service.all().size(), service.averageMarks(), service.countBelowAttendance());
        System.out.println("Grade distribution: " + service.gradeDistribution());
        service.topper().ifPresent(s -> System.out.println("Top performer: " + s));
    }
    private static void printStudents(List<Student> list) {
        if (list.isEmpty()) { System.out.println("No records found."); return; }
        System.out.printf("%-6s %-22s %-16s %8s %-5s %11s %s%n",
                "ID", "NAME", "COURSE", "MARKS", "GRADE", "ATTENDANCE", "STATUS");
        list.forEach(System.out::println);
    }
    private static int readInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(IN.nextLine().trim());
    }
    private static double readDouble(String prompt) {
        System.out.print(prompt);
        return Double.parseDouble(IN.nextLine().trim());
    }
    private static String readText(String prompt) {
        System.out.print(prompt);
        String value = IN.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Field cannot be empty.");
        return value;
    }
}
