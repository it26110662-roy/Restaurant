public class Order {
    private static int nextId = 1;
    private int orderId;
    private String customerName;
    private int tableNumber;

    private MenuItem[] items = new MenuItem[10];
    private int[] quantities = new int[10];
    private int count = 0;
    private double discount = 0;

    public Order(String customerName, int tableNumber) {
        this.orderId = nextId++;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
    }

    public void addItem(MenuItem item) {
        addItem(item, 1);
    }

    public void addItem(MenuItem item, int qty) {
        if (qty <= 0 || count >= items.length) {
            System.out.println("Invalid quantity or order is full!");
            return;
        }
        items[count] = item;
        quantities[count] = qty;
        count++;
        System.out.println("Added: " + item.getName() + " x" + qty);
    }

    public void setDiscount(double percent) {
        if (percent >= 0 && percent <= 50) {
            this.discount = percent;
        } else {
            System.out.println("Discount must be between 0 and 50.");
        }
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public double calculateTotal() {
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum = sum + (items[i].getFinalPrice() * quantities[i]);
        }
        return sum - (sum * discount / 100.0);
    }

    public void printReceipt(String paymentMethod) {
        System.out.println("\n======= RECEIPT =======");
        System.out.println("Order #" + orderId + " | Table #" + tableNumber);
        System.out.println("Customer: " + customerName);
        System.out.println("Payment : " + paymentMethod);
        System.out.println("-----------------------");
        for (int i = 0; i < count; i++) {
            double sub = items[i].getFinalPrice() * quantities[i];
            System.out.println(items[i].getName() + " x" + quantities[i] + " = $" + sub);
        }
        System.out.println("-----------------------");
        if (discount > 0) {
            System.out.println("Discount: " + discount + "%");
        }
        System.out.println("TOTAL: $" + calculateTotal());
        System.out.println("=======================");
    }

    public boolean pay(double cash) {
        double total = calculateTotal();
        if (cash < total) {
            System.out.println("Not enough cash! Needed: $" + total);
            return false;
        }
        System.out.println("Payment successful! Change: $" + (cash - total));
        printReceipt("Cash");
        return true;
    }

    public boolean pay(String cardNumber) {
        if (cardNumber.length() < 12) {
            System.out.println("Invalid card number! Must be at least 12 digits.");
            return false;
        }
        System.out.println("Paid $" + calculateTotal() + " by Card successfully!");
        printReceipt("Card");
        return true;
    }
}