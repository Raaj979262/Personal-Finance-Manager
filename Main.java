import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FinanceManager manager = new FinanceManager();

        while (true) {
            System.out.println("\n--- Personal Finance Manager ---");
            System.out.println("1. Add Income");
            System.out.println("2. Add Expense");
            System.out.println("3. Show All Transactions");
            System.out.println("4. Show Balance Summary");
            System.out.println("5. Save & Exit");
            System.out.println("6. Export Report to PDF");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            if (choice == 1 || choice == 2) {
                System.out.print("Enter date (YYYY-MM-DD): ");
                String date = scanner.nextLine();
                System.out.print("Enter category: ");
                String category = scanner.nextLine();
                System.out.print("Enter amount: ");
                double amount = scanner.nextDouble();
                scanner.nextLine(); // Consume newline
                System.out.print("Enter note (optional): ");
                String note = scanner.nextLine();

                String type = (choice == 1) ? "Income" : "Expense";
                Transaction t = new Transaction(date, type, category, amount, note);
                manager.addTransaction(t);
                System.out.println(type + " added successfully.");
            }

            else if (choice == 3) {
                manager.showAllTransactions();
            }

            else if (choice == 4) {
                System.out.println("Total Income  : ₹" + manager.getTotalIncome());
                System.out.println("Total Expense : ₹" + manager.getTotalExpense());
                System.out.println("Balance       : ₹" + manager.getBalance());
            }

            else if (choice == 5) {
                manager.saveToFile("transactions.txt");
                System.out.println("Data saved. Exiting...");
                break;
            }

            else if (choice == 6) {
                manager.exportToPDF("FinanceReport.pdf");
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}

