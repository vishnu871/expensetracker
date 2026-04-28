import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class tracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Using a Map to store Category (Key) and Amount (Value)
        Map<String, Double> expenses = new HashMap<>();
        double totalAmount = 0.0;

        System.out.println("=== Backend Data Aggregator ===");
        System.out.println("Commands: Enter 'exit' to calculate totals.\n");

        while (true) {
            System.out.print("Enter category: ");
            String category = scanner.next();
            
            if (category.equalsIgnoreCase("exit")) break;

            System.out.print("Enter amount: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // Clear invalid input
                continue;
            }
            
            double amount = scanner.nextDouble();

            // SENIOR MOVE: Use merge() to handle existing or new keys in one line
            expenses.merge(category, amount, Double::sum);
            totalAmount += amount;
        }

        System.out.println("\n--- Final Data Summary ---");
        // Using var for cleaner modern Java syntax
        for (var entry : expenses.entrySet()) {
            double percentage = (totalAmount > 0) ? (entry.getValue() / totalAmount) * 100 : 0;
            System.out.printf("Category: %-10s | Amount: ₹%-8.2f | Share: %.1f%%\n", 
                               entry.getKey(), entry.getValue(), percentage);
        }
        
        System.out.println("--------------------------");
        System.out.printf("Total Aggregated: ₹%.2f\n", totalAmount);
        
        scanner.close();
    }
}