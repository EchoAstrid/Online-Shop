package Models;

 public class Item {
    public int id;
    public  String name;
    public int price;

    public Item(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
   public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return id + ". " + name + " - " + price + " KS ";
    }

}
