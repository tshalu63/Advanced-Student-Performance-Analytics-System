package com.studentanalytics;

public class Student {
    private final int id;
    private String name;
    private String course;
    private double marks;
    private double attendance;

    public Student(int id, String name, String course, double marks, double attendance) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive.");
        this.id = id;
        setName(name);
        setCourse(course);
        setMarks(marks);
        setAttendance(attendance);
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getMarks() { return marks; }
    public double getAttendance() { return attendance; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        this.name = name.trim();
    }
    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) throw new IllegalArgumentException("Course cannot be empty.");
        this.course = course.trim();
    }
    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException("Marks must be between 0 and 100.");
        this.marks = marks;
    }
    public void setAttendance(double attendance) {
        if (attendance < 0 || attendance > 100) throw new IllegalArgumentException("Attendance must be between 0 and 100.");
        this.attendance = attendance;
    }
    public String getGrade() {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 40) return "D";
        return "F";
    }
    public boolean isAttendanceEligible() { return attendance >= 75.0; }

    public String toCsv() {
        return id + "," + clean(name) + "," + clean(course) + "," + marks + "," + attendance;
    }
    private String clean(String value) { return value.replace(",", " "); }

    public static Student fromCsv(String line) {
        String[] p = line.split(",", -1);
        if (p.length != 5) throw new IllegalArgumentException("Invalid student record: " + line);
        return new Student(Integer.parseInt(p[0]), p[1], p[2],
                Double.parseDouble(p[3]), Double.parseDouble(p[4]));
    }
    @Override
    public String toString() {
        return String.format("%-6d %-22s %-16s %7.2f%% %-5s %10.2f%% %s",
                id, name, course, marks, getGrade(), attendance,
                isAttendanceEligible() ? "Eligible" : "Attendance Short");
    }
}
