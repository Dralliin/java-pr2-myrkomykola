package pr2;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;

public class TransactionAnalyzerTest {

    @Test
    public void testCalculateTotalBalance() {
        Transaction t1 = new Transaction("01-01-2023", 100.0, "Дохід");
        Transaction t2 = new Transaction("02-01-2023", -50.0, "Витрата");
        Transaction t3 = new Transaction("03-01-2023", 150.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(t1, t2, t3);

        double result = TransactionAnalyzer.calculateTotalBalance(transactions);

        Assertions.assertEquals(200.0, result, "Розрахунок загального балансу неправильний");
    }

    @Test
    public void testCountTransactionsByMonth() {
        Transaction t1 = new Transaction("01-02-2023", 50.0, "Дохід");
        Transaction t2 = new Transaction("15-02-2023", -20.0, "Витрата");
        Transaction t3 = new Transaction("05-03-2023", 100.0, "Дохід");
        List<Transaction> transactions = Arrays.asList(t1, t2, t3);

        int countFeb = TransactionAnalyzer.countTransactionsByMonth(transactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(transactions, "03-2023");

        Assertions.assertEquals(2, countFeb, "Кількість транзакцій за лютий неправильна");
        Assertions.assertEquals(1, countMar, "Кількість транзакцій за березень неправильна");
    }

    @Test
    public void testParseTransactionsFromCSV() {
        List<String> csvLines = Arrays.asList(
                "05-12-2023,-450,Сільпо",
                "10-12-2023,8000,Зарплата"
        );

        List<Transaction> result = TransactionCSVReader.parseTransactions(csvLines);

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals("05-12-2023", result.get(0).getDate());
        Assertions.assertEquals(-450.0, result.get(0).getAmount());
        Assertions.assertEquals("Сільпо", result.get(0).getDescription());
    }

    @Test
    public void testFindTopExpenses() {
        List<Transaction> transactions = Arrays.asList(
                new Transaction("01-12-2023", -100.0, "Кава"),
                new Transaction("02-12-2023", 5000.0, "Зарплата"),
                new Transaction("03-12-2023", -3200.0, "Оренда"),
                new Transaction("04-12-2023", -1500.0, "Продукти"),
                new Transaction("05-12-2023", -500.0, "Бензин")
        );

        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);

        Assertions.assertEquals(4, topExpenses.size(), "Доходи не повинні потрапляти у витрати");
        Assertions.assertEquals(-3200.0, topExpenses.get(0).getAmount(), "Першою має бути найбільша витрата (-3200)");
        Assertions.assertEquals(-1500.0, topExpenses.get(1).getAmount(), "Другою має бути витрата -1500");
    }
}