import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.Period;

public class UserInfoDisplay {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        try {
            // Display welcome message
            System.out.println("===================================");
            System.out.println("   Welcome to User Info Display");
            System.out.println("===================================\n");
            
            // Get user's name
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            
            // Get user's age
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            
            // Get user's birthdate
            System.out.print("Enter your birthdate (yyyy-MM-dd): ");
            String birthdateString = scanner.nextLine();
            
            // Parse the birthdate
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate birthdate = LocalDate.parse(birthdateString, formatter);
            
            // Calculate if the age matches the birthdate
            LocalDate today = LocalDate.now();
            Period period = Period.between(birthdate, today);
            int calculatedAge = period.getYears();
            
            // Display the information
            System.out.println("\n===================================");
            System.out.println("         User Information");
            System.out.println("===================================");
            System.out.println("Name: " + name);
            System.out.println("Age: " + age + " years old");
            System.out.println("Birthdate: " + birthdate.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")));
            System.out.println("Calculated Age: " + calculatedAge + " years old");
            
            // Check if provided age matches calculated age
            if (age == calculatedAge) {
                System.out.println("✓ Age verification: VALID");
            } else {
                System.out.println("⚠ Age verification: MISMATCH (Birthdate suggests age " + calculatedAge + ")");
            }
            
            System.out.println("===================================\n");
            
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("❌ Error: Invalid date format. Please use yyyy-MM-dd format (e.g., 2000-05-15)");
        } catch (NumberFormatException e) {
            System.out.println("❌ Error: Age must be a valid number.");
        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        } finally {
            // Close the scanner
            scanner.close();
        }
    }
}
