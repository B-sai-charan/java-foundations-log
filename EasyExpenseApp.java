import java.util.ArrayList;
import java.util.Scanner;

public class EasyExpenseApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> titles = new ArrayList<>();
        ArrayList<Double> amounts = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add  2.View  3.Update  4.Delete  5.Exit");
            int choice = sc.nextInt();

            if (choice == 1) { // Add
                System.out.print("Title: ");
                titles.add(sc.next());
                System.out.print("Amount: ");
                amounts.add(sc.nextDouble());
            } 
            else if (choice == 2) { // View
                for (int i = 0; i < titles.size(); i++) {
                    System.out.println(i + ". " + titles.get(i) + " - " + amounts.get(i));
                }
            } 
            else if (choice == 3) { // Update
                System.out.print("Item number to update: ");
                int index = sc.nextInt();
                System.out.print("New amount: ");
                amounts.set(index, sc.nextDouble());
            } 
            else if (choice == 4) { // Delete
                System.out.print("Item number to delete: ");
                int index = sc.nextInt();
                titles.remove(index);
                amounts.remove(index);
            } 
            else if (choice == 5) { // Exit
                break;
            }
        }
        sc.close();
    }
}
