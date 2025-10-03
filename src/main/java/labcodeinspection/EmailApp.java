package labcodeinspection;

import java.util.Scanner;

/**
 * Main application for email management
 */
public final class EmailApp {

    /**
     * Private constructor to prevent instantiation
     */
    private EmailApp() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Main method
     * @param args command line arguments
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public static void main(final String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your first name: ");
            final String firstName = scanner.nextLine();

            System.out.print("Enter your last name: ");
            final String lastName = scanner.nextLine();

            System.out.print("\nDEPARTMENT CODE\n1. for sales\n2. for Development\n3. for accounting\nEnter code: ");
            final int departmentChoice = scanner.nextInt();

            final Email emailAccount = new Email(firstName, lastName);
            emailAccount.setDepartment(departmentChoice);
            emailAccount.generateEmail();
            emailAccount.showInfo();
        }
    }
}