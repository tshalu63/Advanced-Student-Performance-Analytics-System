package com.studentanalytics;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private final Map<Integer, Student> students = new LinkedHashMap<>();
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) throws IOException {
        this.repository = repository;
        for (Student s : repository.loadAll()) students.put(s.getId(), s);
    }

    public void add(Student student) throws IOException {
        if (students.containsKey(student.getId())) throw new IllegalArgumentException("Student ID already exists.");
        students.put(student.getId(), student);
        persist();
    }
    public Student find(int id) { return students.get(id); }
    public List<Student> all() {
        return students.values().stream()
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());
    }
    public List<Student> search(String keyword) {
        String q = keyword.toLowerCase(Locale.ROOT);
        return students.values().stream()
                .filter(s -> s.getName().toLowerCase(Locale.ROOT).contains(q)
                        || s.getCourse().toLowerCase(Locale.ROOT).contains(q)
                        || String.valueOf(s.getId()).contains(q))
                .collect(Collectors.toList());
    }
    public void update(int id, String name, String course, double marks, double attendance) throws IOException {
        Student old = students.get(id);
        if (old == null) throw new NoSuchElementException("Student not found.");
        old.setName(name); old.setCourse(course); old.setMarks(marks); old.setAttendance(attendance);
        persist();
    }
    public void delete(int id) throws IOException {
        if (students.remove(id) == null) throw new NoSuchElementException("Student not found.");
        persist();
    }
    public double averageMarks() {
        return students.values().stream().mapToDouble(Student::getMarks).average().orElse(0);
    }
    public long countBelowAttendance() {
        return students.values().stream().filter(s -> !s.isAttendanceEligible()).count();
    }
    public Map<String, Long> gradeDistribution() {
        return students.values().stream().collect(Collectors.groupingBy(
                Student::getGrade, TreeMap::new, Collectors.counting()));
    }
    public Optional<Student> topper() {
        return students.values().stream().max(Comparator.comparingDouble(Student::getMarks));
    }
    public void exportCsv(java.nio.file.Path path) throws IOException {
        new StudentRepository(path).saveAll(all());
    }
    private void persist() throws IOException { repository.saveAll(students.values()); }
}
