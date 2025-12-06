package Database;

import Models.Item;
import Models.Order;

import java.util.ArrayList;
import java.util.List;

public class FakeDatabase {
    public static List<Item> item = new ArrayList<Item>();
    public static List<Order> order = new ArrayList<Order>();

    static {
        item.add(new Item(1, "Potato Chips", 2500));
        item.add(new Item(2, "Ice Cream", 2000));
        item.add(new Item(3, "Chocolate", 7500));
        item.add(new Item(4, "Energy Drink", 3500));
        item.add(new Item(5, "Nuts", 8000));

    }
}
