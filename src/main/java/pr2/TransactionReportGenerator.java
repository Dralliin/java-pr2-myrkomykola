package pr2;

import java.util.List;
import java.util.Map;

public abstract class TransactionReportGenerator {

    public static void printBalanceReport(double totalBalance) {
        System.out.println("Загальний баланс: " + totalBalance);
    }

    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.println("Кількість транзакцій за " + monthYear + ": " + count);
    }

    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n10 найбільших витрат:");
        for (Transaction expense : topExpenses) {
            System.out.println(expense.getDescription() + ": " + expense.getAmount());
        }
    }

    public static void printPeriodExpensesReport(String startDate, String endDate, Transaction maxExpense, Transaction minExpense) {
        System.out.println("\nАналіз витрат за період з " + startDate + " по " + endDate + ":");
        if (maxExpense != null && minExpense != null) {
            System.out.println("Найбільша витрата: " + maxExpense.getDescription() + " (" + maxExpense.getAmount() + " грн, дата: " + maxExpense.getDate() + ")");
            System.out.println("Найменша витрата: " + minExpense.getDescription() + " (" + minExpense.getAmount() + " грн, дата: " + minExpense.getDate() + ")");
        } else {
            System.out.println("За вказаний період витрат не знайдено.");
        }
    }

    public static void printVisualExpensesReport(String title, Map<String, Double> expensesMap) {
        System.out.println("\n" + title + " (1 '*' = 1000 грн):");
        for (Map.Entry<String, Double> entry : expensesMap.entrySet()) {
            int starsCount = (int) (entry.getValue() / 1000);
            String stars = "*".repeat(Math.max(0, starsCount));
            System.out.printf("%-25s | %8.2f грн | %s%n", entry.getKey(), entry.getValue(), stars);
        }
    }
}