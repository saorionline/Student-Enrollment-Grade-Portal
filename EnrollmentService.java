/* 2. EnrollmentService.java (The Manager)
Think of this as the Brain or the Gatekeeper.

It handles "External" logic—things that require looking at the "big picture."

The Conflict Logic lives here: To know if a student has an overlapping schedule, the Service needs to talk to the Database (via the DAO) to see all the other courses that student is taking. An individual Enrollment object can't see the rest of the database; the EnrollmentService can.

How they work together (The Workflow)
EnrollmentApp tells the Service: "Please enroll Student A in Course B."

EnrollmentService asks the DAO: "Get me all courses for Student A."

EnrollmentService runs the logic: "Does Course B overlap with any of these?"

If NO conflict: The Service creates a new Enrollment object and tells the DAO to save it. */

// EnrollmentService.java
public class EnrollmentService {
    private EnrollmentDAO enrollmentDao; // Access to the DB

    public String processEnrollment(int studentId, int courseId) {
        // 1. Logic: Check for schedule conflicts
        if (hasScheduleConflict(studentId, courseId)) {
            return "Error: Schedule overlap detected!";
        }

        // 2. Logic: Check if already enrolled (Junction Logic)
        if (enrollmentDao.isAlreadyEnrolled(studentId, courseId)) {
            return "Error: Student is already in this course.";
        }

        // 3. Success: Create the object and save it
        Enrollment newEnrollment = new Enrollment(studentId, courseId);
        enrollmentDao.save(newEnrollment);
        
        return "Success: Student enrolled.";
    }
}