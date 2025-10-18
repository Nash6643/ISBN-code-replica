import java.util.Random;
import java.util.Scanner;

public class ISBNGenerator {

    // Main method to run the generator
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Get book name input (for context, not used in math)
        System.out.println("Enter the book name:");
        String bookName = scanner.nextLine();

        // 2. Generate and display the ISBN
        String generatedIsbn = generateRandomValidISBN();

        System.out.println("\n--- ISBN Generation ---");
        System.out.println("Book Name: " + bookName);
        System.out.println("Generated ISBN-13 (for testing/mockup only): " + formatISBN(generatedIsbn));
        System.out.println("-----------------------");
        System.out.println("⚠️ NOTE: This code is structurally valid but NOT an officially registered ISBN.");

        scanner.close();
    }

    /**
     * Generates a structurally valid 13-digit ISBN by creating a random
     * 12-digit base and calculating the final checksum digit.
     * @return A 13-digit ISBN string.
     */
    public static String generateRandomValidISBN() {
        Random random = new Random();
        StringBuilder isbnBase = new StringBuilder();

        // Element 1: Prefix (must be 978 or 979)
        // We'll use 978 for simplicity
        isbnBase.append("978");

        // Elements 2, 3, 4: Registration Group, Registrant, and Publication Elements
        // These 9 digits are generated randomly for a mock code
        // They typically follow a specific length structure, but we'll use a total of 9 random digits.
        for (int i = 0; i < 9; i++) {
            isbnBase.append(random.nextInt(10));
        }

        // The current string is 12 digits long (e.g., 978-X-XX-XXXXXX)
        String isbn12 = isbnBase.toString();

        // Element 5: Check Digit Calculation (Modulus 10, weights 1 and 3)
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(isbn12.charAt(i));
            // Weights alternate: 1, 3, 1, 3, ...
            int weight = (i % 2 == 0) ? 1 : 3;
            sum += digit * weight;
        }

        // Check digit is the single digit required to make the total sum a multiple of 10.
        int checkDigit = (10 - (sum % 10)) % 10;

        return isbn12 + checkDigit;
    }

    /**
     * Helper to format the 13-digit string with hyphens for readability.
     * @param isbn The raw 13-digit ISBN string.
     * @return The formatted ISBN string.
     */
    public static String formatISBN(String isbn) {
        // This is a rough, readable format, as the hyphenation rules are complex
        // and depend on the length of the group and publisher codes.
        if (isbn.length() == 13) {
            return isbn.substring(0, 3) + "-" +
                   isbn.substring(3, 4) + "-" +
                   isbn.substring(4, 8) + "-" +
                   isbn.substring(8, 12) + "-" +
                   isbn.substring(12);
        }
        return isbn;
    }
}
