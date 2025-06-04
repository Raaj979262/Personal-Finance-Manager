import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

public class FinanceManager {
    private List<Transaction> transactions;

    public FinanceManager() {
        transactions = new ArrayList<>();
        loadFromFile("transactions.txt");
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
    }

    public void showAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.println("\nDate\t\tType\tCategory\tAmount\tNote");
        System.out.println("-------------------------------------------------------------");
        for (Transaction t : transactions) {
            System.out.printf("%s\t%s\t%s\t₹%.2f\t%s\n",
                t.getDate(), t.getType(), t.getCategory(), t.getAmount(), t.getNote());
        }
    }

    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("Income")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : transactions) {
            if (t.getType().equalsIgnoreCase("Expense")) {
                total += t.getAmount();
            }
        }
        return total;
    }

    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Transaction t : transactions) {
                writer.println(t.getDate() + "," + t.getType() + "," + t.getCategory() + "," +
                        t.getAmount() + "," + t.getNote());
            }
        } catch (IOException e) {
            System.out.println("Error saving to file: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) return;
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String[] parts = scanner.nextLine().split(",", 5);
                if (parts.length == 5) {
                    Transaction t = new Transaction(parts[0], parts[1], parts[2],
                            Double.parseDouble(parts[3]), parts[4]);
                    transactions.add(t);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading from file: " + e.getMessage());
        }
    }

    public void exportToPDF(String filename) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(filename));
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("Personal Finance Report", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);
            document.add(new Paragraph(" ")); // Blank line

            PdfPTable table = new PdfPTable(5); // 5 columns: Date, Type, Category, Amount, Note
            table.setWidthPercentage(100);
            addTableHeader(table, new String[]{"Date", "Type", "Category", "Amount", "Note"});

            for (Transaction t : transactions) {
                table.addCell(t.getDate());
                table.addCell(t.getType());
                table.addCell(t.getCategory());
                table.addCell("₹" + String.format("%.2f", t.getAmount()));
                table.addCell(t.getNote());
            }

            document.add(table);
            document.add(new Paragraph(" "));

            Font bold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            document.add(new Paragraph("Total Income  : ₹" + String.format("%.2f", getTotalIncome()), bold));
            document.add(new Paragraph("Total Expense : ₹" + String.format("%.2f", getTotalExpense()), bold));
            document.add(new Paragraph("Balance       : ₹" + String.format("%.2f", getBalance()), bold));

            System.out.println("✅ PDF report generated: " + filename);
        } catch (Exception e) {
            System.out.println("Error generating PDF: " + e.getMessage());
        } finally {
            document.close();
        }
    }

    private void addTableHeader(PdfPTable table, String[] headers) {
        Font headerFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        for (String header : headers) {
            PdfPCell cell = new PdfPCell();
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            cell.setPhrase(new Phrase(header, headerFont));
            table.addCell(cell);
        }
    }
}

