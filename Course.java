
public class Course {

    private String courseCode;
    private String courseTitle;
    private int creditHours;
    private int capacity;
    private int registeredStudents;

    // Constructor
    public Course(String courseCode, String courseTitle, int creditHours, int capacity) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        setCreditHours(creditHours);
        setCapacity(capacity);
        this.registeredStudents = 0;
    }

    // Getters
    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRegisteredStudents() {
        return registeredStudents;
    }

    // Setters
    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours > 0) {
            this.creditHours = creditHours;
        } else {
            throw new IllegalArgumentException("Credit hours must be greater than zero.");
        }
    }

    public void setCapacity(int capacity) {
        if (capacity > 0 && capacity >= registeredStudents) {
            this.capacity = capacity;
        } else {
            throw new IllegalArgumentException(
                "Capacity must be positive and cannot be less than registered students."
            );
        }
    }

    // Register a student
    public boolean registerStudent() {
        if (registeredStudents < capacity) {
            registeredStudents++;
            return true;
        }
        return false;
    }

    // Remove a student
    public boolean removeStudent() {
        if (registeredStudents > 0) {
            registeredStudents--;
            return true;
        }
        return false;
    }

    // Get available slots
    public int getAvailableSlots() {
        return capacity - registeredStudents;
    }

    // Display course details
    @Override
    public String toString() {
        return "Course Code: " + courseCode +
               "\nCourse Title: " + courseTitle +
               "\nCredit Hours: " + creditHours +
               "\nCapacity: " + capacity +
               "\nRegistered Students: " + registeredStudents +
               "\nAvailable Slots: " + getAvailableSlots();
    }
}
