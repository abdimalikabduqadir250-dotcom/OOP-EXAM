import java.util.Scanner;

public class VUCourses {

    // (b) Declare the variables as class-level (static) variables
    static String[] moduleNames;
    static String[] moduleCodes;
    static int[] tuitionFees;

    public static void main(String[] args) {

        // (b) Initialize the arrays with the data from the table
        moduleNames = new String[]{
                "BSc. Software Engineering",
                "BSc. Information Technology", 
                "BSc. Computer Science",
                "BSc. Computer Engineering"
        };
        moduleCodes = new String[]{
                "BSF",
                "BIT", 
                "BCS",
                "BCE"
        };
        tuitionFees = new int[]{
                900000,
                750000,
                800000,
                950000
        };

        // (b) Declare and initialize variables for user input and search logic
        String enteredCode;
        boolean found = false;
        int foundIndex = -1;

        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter the ModuleCode
        System.out.print("Please enter the Module Code (e.g., BSF, BIT): ");
        enteredCode = scanner.nextLine().trim().toUpperCase();

        // Search for the entered code in our moduleCodes array
        for (int i = 0; i < moduleCodes.length; i++) {
            if (moduleCodes[i].equals(enteredCode)) {
                found = true;
                foundIndex = i;
                break;
            }
        }

        // Display the result
        if (found) {
            System.out.println("\n--- Course Found ---");
            System.out.println("Module Name: " + moduleNames[foundIndex]);
            System.out.println("Module Code: " + moduleCodes[foundIndex]);
            System.out.println("Tuition Fee: UGX " + tuitionFees[foundIndex]);
        } else {
            System.out.println("\nWrong Module Code details");
        }

        scanner.close();
    }
}