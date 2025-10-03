package labcodeinspection;

import java.util.Locale;

/**
 * Email class for managing employee email accounts
 */
public class Email {

    /** Employee's first name */
    private final String firstName;

    /** Employee's last name */
    private final String lastName;

    /** Generated password */
    private String passwordValue;

    /** Department code */
    private String department;

    /** Default password length */
    private static final int DEFAULT_LENGTH = 8;

    /** Generated email address */
    private String emailAddress;

    /**
     * Constructor for Email
     * @param firstName employee's first name
     * @param lastName employee's last name
     */
    public Email(final String firstName, final String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Display email information
     */
    @SuppressWarnings("PMD.SystemPrintln")
    public void showInfo() {
        System.out.println("\nFIRST NAME= " + firstName + "\nLAST NAME= " + lastName);
        System.out.println("DEPARTMENT= " + department + "\nEMAIL= " + emailAddress + "\nPASSWORD= " + passwordValue);
    }

    /**
     * Set department based on choice
     * @param depChoice department code
     */
    public void setDepartment(final int depChoice) {
        switch (depChoice) {
            case 1:
                this.department = "sales";
                break;
            case 2:
                this.department = "dev";
                break;
            case 3:
                this.department = "acct";
                break;
            default:
                this.department = "unknown";
                break;
        }
    }

    /**
     * Generate random password
     * @param length password length
     * @return generated password
     */
    private String randomPassword(final int length) {
        final String set = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890#$&@*";
        final char[] passwordArray = new char[length];
        for (int i = 0; i < length; i++) {
            final int rand = (int) (Math.random() * set.length());
            passwordArray[i] = set.charAt(rand);
        }
        return new String(passwordArray);
    }

    /**
     * Generate complete email address
     */
    public void generateEmail() {
        this.passwordValue = this.randomPassword(DEFAULT_LENGTH);
        final String firstLower = this.firstName.toLowerCase(Locale.ENGLISH);
        final String lastLower = this.lastName.toLowerCase(Locale.ENGLISH);
        this.emailAddress = firstLower + lastLower + "@" + this.department + ".espol.edu.ec";
    }
}