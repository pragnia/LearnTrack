package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class StudentService {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public ArrayList<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(int id) throws EntityNotFoundException {
        for (Student s : students) {
            if (s.getId() == id)
                return s;
        }
        throw new EntityNotFoundException("Student not found: " + id);
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student s = getStudentById(id);
        s.setActive(false);
    }
}
