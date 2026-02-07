package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import java.util.ArrayList;

public class EnrollmentService {

    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enrollStudent(Enrollment e) {
        enrollments.add(e);
    }

    public ArrayList<Enrollment> getEnrollments() {
        return enrollments;
    }
}
