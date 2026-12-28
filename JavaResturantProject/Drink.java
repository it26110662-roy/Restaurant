public class Drink extends MenuItem {
    private final double TAX = 0.05;
    private String size;

    public Drink(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    public double getFinalPrice() {
        return getPrice() + (getPrice() * TAX);
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println(" (Drink - " + size + ")");
    }
}