import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {

        // (b) Declare variables
        String moduleCode;
        String moduleName;
        int tuition;

        // Prompt the user
        try ( // Create Scanner object for input
                Scanner input = new Scanner(System.in)) {
            // Prompt the user
            System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");
            moduleCode = input.nextLine();
            // Initialize with default values
            moduleName = "";
            tuition = 0;
            // (c) Check module code and set details
            if (moduleCode.equalsIgnoreCase("BSF")) {
                moduleName = "BSc. Software Engineering";
                tuition = 900000;
            } else if (moduleCode.equalsIgnoreCase("BIT")) {
                moduleName = "BSc. Information Technology";
                tuition = 750000;
            } else if (moduleCode.equalsIgnoreCase("BCS")) {
                moduleName = "BSc. Computer Science";
                tuition = 800000;
            } else if (moduleCode.equalsIgnoreCase("BCE")) {
                moduleName = "BSc. Computer Engineering";
                tuition = 950000;
            }   // Output results
            if (tuition == 0) {
                System.out.println("Wrong Module Code details");
            } else {
                System.out.println("Module Code : " + moduleCode.toUpperCase());
                System.out.println("Module Name : " + moduleName);
                System.out.println("Tuition     : " + tuition);
            }
            // Close Scanner
        }
    }
}