import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseApp{
    static class Expense {
        final int id;
        String title;
        double amount;

        Expense(int id, String title, double amount) {
            this.id = id;
            this.title = title;
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Expense> expenses = new ArrayList<>();
        int nextId = 1;

        while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            System.out.print("Choice: ");
            if (!sc.hasNextInt()) {
                sc.nextLine();
                continue;
            }
            int choice = sc.nextInt();
            sc.nextLine(); // flush trailing '\n'

            if (choice == 1) {
                System.out.print("Title: ");
                String title = sc.nextLine().trim();
                System.out.print("Amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                expenses.add(new Expense(nextId++, title, amount));
            } else if (choice == 2) {
                for (Expense e : expenses) {
                    System.out.printf("#%d | %s | %.2f%n", e.id, e.title, e.amount);
                }
            } else if (choice == 3) {
                System.out.print("ID to update: ");
                int id = sc.nextInt();
                System.out.print("New amount: ");
                double amount = sc.nextDouble();
                sc.nextLine();
                for (Expense e : expenses) {
                    if (e.id == id) {
                        e.amount = amount;
                        break;
                    }
                }
            } else if (choice == 4) {
                System.out.print("ID to delete: ");
                int id = sc.nextInt();
                sc.nextLine();
                expenses.removeIf(e -> e.id == id);
            } else if (choice == 5) {
                break;
            }
        }
        sc.close();
    }
}