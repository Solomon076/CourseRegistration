
public class Main {

    public static void main(String[] args) {

        // Create RegistrationSystem
        RegistrationSystem system = new RegistrationSystem();

        // Create three courses
        Course course1 = new Course("CS101", "Introduction to Programming", 3, 3);
        Course course2 = new Course("CS102", "Database Systems", 4, 2);
        Course course3 = new Course("CS103", "Computer Networks", 3, 4);

        // Add courses to the registration system
        System.out.println("ADDING COURSES");
        system.addCourse(course1);
        system.addCourse(course2);
        system.addCourse(course3);

        // Display all available courses
        System.out.println("\nAVAILABLE COURSES");
        system.displayCourses();

        // Register students for different courses
        System.out.println("\nREGISTERING STUDENTS");
        system.registerStudent("CS101");
        system.registerStudent("CS102");
        system.registerStudent("CS103");

        // Register students until CS101 reaches capacity
        System.out.println("\nFILLING CS101 COURSE");

        Course selectedCourse = system.findCourse("CS101");

        while (selectedCourse.getAvailableSlots() > 0) {
            system.registerStudent("CS101");
        }

        // Attempt to register another student for a full course
        System.out.println("\nATTEMPTING REGISTRATION FOR FULL COURSE");
        system.registerStudent("CS101");

        // Remove a registration
        System.out.println("\nREMOVING A REGISTRATION");
        system.removeRegistration("CS101");

        // Display updated course information
        System.out.println("\nUPDATED CS101 COURSE");
        System.out.println(system.findCourse("CS101"));

        // Attempt to set capacity below registered students
        System.out.println("\nTESTING INVALID CAPACITY");

        try {
            selectedCourse.setCapacity(1);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid operation: " + e.getMessage());
        }

        // Display all courses at the end
        System.out.println("\nFINAL COURSE REGISTRATION DETAILS");
        system.displayCourses();
    }
}
