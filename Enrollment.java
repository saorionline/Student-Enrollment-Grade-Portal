// Enrollment.java (The Junction Logic)
public class Enrollment {
    private int studentId;
    private int courseId;
    private double finalGrade;
    private LocalDate enrollmentDate;

    // Logic to ensure a student isn't added to the same course twice
}

/* 1. Enrollment.java (The Entity / Model)
Think of this as the Data Template. Its only job is to be a container for information.

It represents a single row in your Enrollments junction table.

The Logic here is "Internal": You might put a small check inside a setter method to ensure a grade isn't negative, but it doesn't know about other students or the database. */