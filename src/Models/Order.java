package Models;

public class Order {
    public Item item;
    public  int quantity;
    public int total;

    public Order(Item item, int quantity) {
        this.item = item;
        this.quantity = quantity;
        this.total = item.getPrice() * quantity;
    }

    public Item getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTotal() {
        return total;
    }

}


