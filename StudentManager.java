package service;

import java.util.*;
import model.Student;
import exceptions.StudentNotFoundException;
import util.Loader;

public class StudentManager implements RecordActions {
    private Map<Integer, Student> map = new HashMap<>();

    @Override
    public void addStudent(Student s) throws InterruptedException {
        if (s == null || s.getRollNo() == null) {
            System.out.println("Invalid student data. Cannot add.");
            return;
        }
        if (map.containsKey(s.getRollNo())) {
            System.out.println("Duplicate roll number. Add aborted.");
            return;
        }
        // simulate loading using a thread
        Thread t = new Thread(new Loader("Adding student " + s.getRollNo()));
        t.start();
        t.join(); // wait for loading to finish before adding
        map.put(s.getRollNo(), s);
        System.out.println("Student added successfully.\n");
    }

    @Override
    public void deleteStudent(Integer roll) throws StudentNotFoundException {
        if (roll == null || !map.containsKey(roll)) {
            throw new StudentNotFoundException("Student with roll " + roll + " not found.");
        }
        map.remove(roll);
        System.out.println("Student deleted successfully.\n");
    }

    @Override
    public void updateStudent(Student s) throws StudentNotFoundException {
        Integer r = s.getRollNo();
        if (r == null || !map.containsKey(r)) {
            throw new StudentNotFoundException("Student with roll " + r + " not found. Cannot update.");
        }
        // simulate loading thread for update
        Thread t = new Thread(new Loader("Updating student " + r));
        t.start();
        try { t.join(); } catch (InterruptedException ie) { /* ignore */ }
        map.put(r, s);
        System.out.println("Student updated successfully.\n");
    }

    @Override
    public Student searchStudent(Integer roll) throws StudentNotFoundException {
        if (roll == null || !map.containsKey(roll)) {
            throw new StudentNotFoundException("Student with roll " + roll + " not found.");
        }
        return map.get(roll);
    }

    @Override
    public void viewAllStudents() {
        if (map.isEmpty()) {
            System.out.println("No students available.\n");
            return;
        }
        for (Student s : map.values()) s.display();
    }
}
