public class Food extends MenuItem {
    private final double TAX = 0.10;
    private boolean spicy;

    public Food(String name, double price, boolean spicy) {
        super(name, price);
        this.spicy = spicy;
    }

    public double getFinalPrice() {
        return getPrice() + (getPrice() * TAX);
    }

    public void displayInfo() {
        super.displayInfo();
        if (spicy) {
            System.out.println(" (Food - Spicy)");
        } else {
            System.out.println(" (Food - Regular)");
        }
    }
}