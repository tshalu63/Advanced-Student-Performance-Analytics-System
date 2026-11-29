package com.studentanalytics;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;

/** Handles CSV persistence so application logic stays separate from storage. */
public class StudentRepository {
    private final Path dataFile;

    public StudentRepository(Path dataFile) {
        this.dataFile = dataFile;
    }

    public List<Student> loadAll() throws IOException {
        if (!Files.exists(dataFile)) return new ArrayList<>();
        List<Student> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(dataFile);
        for (int i = 1; i < lines.size(); i++) {
            if (!lines.get(i).trim().isEmpty()) {
                try { result.add(Student.fromCsv(lines.get(i))); }
                catch (RuntimeException ex) {
                    System.err.println("Skipping invalid data row " + (i + 1) + ": " + ex.getMessage());
                }
            }
        }
        return result;
    }

    public void saveAll(Collection<Student> students) throws IOException {
        Path parent = dataFile.toAbsolutePath().getParent();
        if (parent != null) Files.createDirectories(parent);
        List<String> lines = new ArrayList<>();
        lines.add("id,name,course,marks,attendance");
        lines.addAll(students.stream().map(Student::toCsv).collect(Collectors.toList()));
        Path temp = dataFile.resolveSibling(dataFile.getFileName() + ".tmp");
        Files.write(temp, lines);
        try {
            Files.move(temp, dataFile, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(temp, dataFile, StandardCopyOption.REPLACE_EXISTING);
        }
    }
}
