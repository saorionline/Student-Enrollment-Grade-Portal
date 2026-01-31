// EnrollmentDAO.java
import java.util.List;

public interface EnrollmentDAO {
    void enrollStudent(int studentId, int courseId);
    void updateGrade(int studentId, int courseId, double grade);
    List<Student> getStudentsInCourse(int courseId);
    List<Course> getStudentSchedule(int studentId);
    void removeEnrollment(int studentId, int courseId);
}