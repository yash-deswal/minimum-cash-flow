import java.util.*;

public class MinimizeCashFlow {

    static class Transaction {
        String from;
        String to;
        long amount;

        Transaction(String from, String to, long amount) {
            this.from = from;
            this.to = to;
            this.amount = amount;
        }
    }

    static class PersonBalance {
        String name;
        long amount;

        PersonBalance(String name, long amount) {
            this.name = name;
            this.amount = amount;
        }
    }

    public static List<Transaction> minimizeCashFlow(List<Transaction> transactions) {

        Map<String, Long> balance = new HashMap<>();

        // Calculate net balance
        for (Transaction t : transactions) {

            balance.put(
                    t.from,
                    balance.getOrDefault(t.from, 0L) - t.amount
            );

            balance.put(
                    t.to,
                    balance.getOrDefault(t.to, 0L) + t.amount
            );
        }

        Queue<PersonBalance> debtors = new LinkedList<>();
        Queue<PersonBalance> creditors = new LinkedList<>();

        for (Map.Entry<String, Long> entry : balance.entrySet()) {

            long amt = entry.getValue();

            if (amt < 0) {
                debtors.offer(
                        new PersonBalance(entry.getKey(), -amt)
                );
            } else if (amt > 0) {
                creditors.offer(
                        new PersonBalance(entry.getKey(), amt)
                );
            }
        }

        List<Transaction> result = new ArrayList<>();

        while (!debtors.isEmpty() && !creditors.isEmpty()) {

            PersonBalance debtor = debtors.poll();
            PersonBalance creditor = creditors.poll();

            long settleAmount =
                    Math.min(debtor.amount, creditor.amount);

            result.add(
                    new Transaction(
                            debtor.name,
                            creditor.name,
                            settleAmount
                    )
            );

            debtor.amount -= settleAmount;
            creditor.amount -= settleAmount;

            if (debtor.amount > 0) {
                debtors.offer(debtor);
            }

            if (creditor.amount > 0) {
                creditors.offer(creditor);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of transactions: ");
        int n = sc.nextInt();

        List<Transaction> transactions = new ArrayList<>();

        System.out.println("\nEnter transactions:");
        System.out.println("Format: debtor creditor amount");

        for (int i = 0; i < n; i++) {

            String debtor = sc.next();
            String creditor = sc.next();
            long amount = sc.nextLong();

            transactions.add(
                    new Transaction(
                            debtor,
                            creditor,
                            amount
                    )
            );
        }

        List<Transaction> optimized =
                minimizeCashFlow(transactions);

        System.out.println("\nOptimized Transactions:");

        if (optimized.isEmpty()) {
            System.out.println("No transactions required.");
            return;
        }

        for (Transaction t : optimized) {
            System.out.println(
                    t.from + " pays " +
                    t.to + " ₹" +
                    t.amount
            );
        }

        sc.close();
    }
}
