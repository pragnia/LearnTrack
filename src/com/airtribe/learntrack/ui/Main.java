package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.*;
import java.util.Scanner;

public class Main {

    static StudentService studentService = new StudentService();
    static CourseService courseService = new CourseService();
    static EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== LearnTrack Menu =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");

            int ch = sc.nextInt();

            try {
                switch (ch) {
                    case 1 -> studentMenu(sc);
                    case 2 -> courseMenu(sc);
                    case 3 -> enrollmentMenu(sc);
                    case 0 -> {
                        System.out.println("Thank You!");
                        return;
                    }
                    default -> System.out.println("Invalid Option!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    static void studentMenu(Scanner sc) throws Exception {
        System.out.println("\n1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Deactivate Student");

        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("First Name: ");
            String fn = sc.next();
            System.out.print("Last Name: ");
            String ln = sc.next();
            System.out.print("Batch: ");
            String batch = sc.next();

            int id = IdGenerator.getNextStudentId();
            Student s = new Student(id, fn, ln, batch);
            studentService.addStudent(s);

            System.out.println("Student Added ID: " + id);
        }

        else if (ch == 2) {
            for (Student s : studentService.getAllStudents())
                System.out.println(s.getId() + " " + s.getDisplayName() + " Active: " + s.isActive());
        }

        else if (ch == 3) {
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            studentService.deactivateStudent(id);
            System.out.println("Student Deactivated");
        }
    }

    static void courseMenu(Scanner sc) throws Exception {
        System.out.println("\n1. Add Course");
        System.out.println("2. View Courses");

        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Course Name: ");
            String name = sc.next();
            System.out.print("Description: ");
            String desc = sc.next();
            System.out.print("Duration Weeks: ");
            int dur = sc.nextInt();

            int id = IdGenerator.getNextCourseId();
            Course c = new Course(id, name, desc, dur);
            courseService.addCourse(c);

            System.out.println("Course Added ID: " + id);
        }

        else if (ch == 2) {
            for (Course c : courseService.getAllCourses())
                System.out.println(c.getId() + " " + c.getCourseName());
        }
    }

    static void enrollmentMenu(Scanner sc) {
        System.out.println("\n1. Enroll Student");

        int ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Student ID: ");
            int sid = sc.nextInt();
            System.out.print("Course ID: ");
            int cid = sc.nextInt();

            Enrollment e = new Enrollment(IdGenerator.getNextEnrollmentId(), sid, cid);
            enrollmentService.enrollStudent(e);

            System.out.println("Enrollment Successful!");
        }
    }
}
