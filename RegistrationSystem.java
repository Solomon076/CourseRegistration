
import java.util.ArrayList;

public class RegistrationSystem {

    private ArrayList<Course> courses;

    // Constructor
    public RegistrationSystem() {
        courses = new ArrayList<>();
    }

    // Add a course
    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }

        if (findCourse(course.getCourseCode()) != null) {
            System.out.println("Course already exists: " + course.getCourseCode());
            return false;
        }

        courses.add(course);
        System.out.println("Course added successfully: " + course.getCourseCode());
        return true;
    }

    // Find a course
    public Course findCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode)) {
                return course;
            }
        }

        return null;
    }

    // Register a student
    public boolean registerStudent(String courseCode) {
        Course course = findCourse(courseCode);

        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return false;
        }

        if (course.registerStudent()) {
            System.out.println("Student registered successfully for " + courseCode);
            return true;
        } else {
            System.out.println("Registration failed. Course is full: " + courseCode);
            return false;
        }
    }

    // Remove a registration
    public boolean removeRegistration(String courseCode) {
        Course course = findCourse(courseCode);

        if (course == null) {
            System.out.println("Course not found: " + courseCode);
            return false;
        }

        if (course.removeStudent()) {
            System.out.println("Registration removed successfully from " + courseCode);
            return true;
        } else {
            System.out.println("No students are registered for " + courseCode);
            return false;
        }
    }

    // Display all courses
    public void displayCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        for (Course course : courses) {
            System.out.println("-----------------------------");
            System.out.println(course);
        }

        System.out.println("-----------------------------");
    }
}
