# Design Notes – LearnTrack Project

This document explains the important design decisions and clean coding practices
used in the LearnTrack project.

---

## 1. Why ArrayList Instead of Array?

We used ArrayList instead of arrays because:

- ArrayList allows dynamic resizing (we don't need to know size in advance).
- Easy to add, remove, and search elements.
- Provides built-in methods like add(), remove(), size(), etc.

Hence, ArrayList is more flexible and efficient for managing Students, Courses,
and Enrollments.

---

## 2. Where Static Members Were Used and Why?

Static members were used in the IdGenerator utility class.

Example:
- studentIdCounter
- courseIdCounter
- enrollmentIdCounter

Why static?
- ID counters should be shared across the entire application.
- Static ensures only one copy of the variable exists.
- It allows easy access using class name without creating objects.

Example:
IdGenerator.getNextStudentId()

This ensures unique IDs throughout the system.

---

## 3. Where Inheritance Was Used and Its Benefits

Inheritance was implemented using:

Person → Student

Person is the base class containing:
- id
- firstName
- lastName
- email

Student extends Person and adds:
- batch
- active

Benefits:
- Code reuse
- Cleaner design
- Avoids duplication of common fields
- Demonstrates OOP inheritance and polymorphism

Method overriding was used in:
getDisplayName()

This demonstrates runtime polymorphism.


