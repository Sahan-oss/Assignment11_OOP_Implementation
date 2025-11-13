package registration;


public class Course {
    private String code;
    private String title;
    private int maxStudents;
    private int enrolledCount = 0;


    public boolean enroll() {
        if (enrolledCount < maxStudents) { enrolledCount++; return true; }
        return false;
    }
}