package service;

import model.Student;
import exceptions.StudentNotFoundException;

public interface RecordActions {
    void addStudent(Student s) throws InterruptedException;
    void deleteStudent(Integer roll) throws StudentNotFoundException;
    void updateStudent(Student s) throws StudentNotFoundException;
    Student searchStudent(Integer roll) throws StudentNotFoundException;
    void viewAllStudents();
}
