package OnlineShopApp;
import Database.FakeDatabase;
import Models.Item;
import Models.Order;

import java.util.Scanner;

public class Main {

public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

    while (true) {
        System.out.println("\nWelcome From OnlineShop");
        System.out.println("1. View Items");
        System.out.println("2. Order");
        System.out.println("3. Exit");
        System.out.println("Choose: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                showItemList();
                break;
            case 2:
                order(sc);
                break;
            case 3:
                System.out.println("Thank you for using OnlineShop");
                return;

            default:
                System.out.println("Invalid choice");

        }
    }
}

private static void showItemList() {
    System.out.println("\n---- Item List ----");
       for (Item i : FakeDatabase.item) {
     System.out.println(i);
}
}
private static void order(Scanner sc) {
    showItemList();
    System.out.println("\nEnter Item Id: ");
    int id = sc.nextInt();

    Item selected = null;

     for (Item i : FakeDatabase.item){
         if (i.getId() == id) {
             selected = i;
             break;
         }
     }

     if (selected == null) {
         System.out.println("Item not found");
         return;
     }

     System.out.println("Enter Qty: ");
     int quantity = sc.nextInt();

     Order order = new Order(selected, quantity);
     FakeDatabase .order.add(order);

     System.out.println("\n---- Order ----");
     System.out.println("Item: " + selected.getName());
     System.out.println("Price: " + selected.getPrice() + " KS");
     System.out.println("Quantity: " +  quantity);
     System.out.println("Total: " + order.getTotal() + " KS");

}
}




