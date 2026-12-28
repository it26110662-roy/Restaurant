import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        MenuItem[] menu = new MenuItem[20];
        menu[0] = new Food("Burger", 8.0, false);
        menu[1] = new Food("Spicy Pizza", 10.0, true);
        menu[2] = new Food("Shawarma", 6.5, false);
        menu[3] = new Drink("Orange Juice", 3.0, "Medium");
        menu[4] = new Drink("Coffee", 2.5, "Small");
        int menuCount = 5;

        System.out.println("=== Restaurant System ===");
        System.out.print("Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Table Number: ");
        int table = sc.nextInt();

        Order order = new Order(name, table);
        int choice;

        do {
            System.out.println("\n1.Show Menu  2.Order Item  3.Discount  4.Receipt  5.Pay  6.Add Meal  0.Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showMenu(menu, menuCount);
                    break;
                case 2:
                    showMenu(menu, menuCount);
                    System.out.print("Item number (1-" + menuCount + "): ");
                    int idx = sc.nextInt() - 1;
                    if (idx >= 0 && idx < menuCount) {
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        if (qty == 1) {
                            order.addItem(menu[idx]);
                        } else {
                            order.addItem(menu[idx], qty);
                        }
                    } else {
                        System.out.println("Invalid item.");
                    }
                    break;
                case 3:
                    System.out.print("Discount % (0-50): ");
                    order.setDiscount(sc.nextDouble());
                    break;
                case 4:
                    if (order.isEmpty()) {
                        System.out.println("Order is empty.");
                    } else {
                        order.printReceipt("Unpaid");
                    }
                    break;
                case 5:
                    if (order.isEmpty()) {
                        System.out.println("Order is empty.");
                    } else {
                        System.out.println("Total: $" + order.calculateTotal());
                        System.out.print("Payment Method (1. Cash, 2. Card): ");
                        int payType = sc.nextInt();
                        boolean paid = false;

                        if (payType == 1) {
                            System.out.print("Enter Cash: ");
                            paid = order.pay(sc.nextDouble());
                        } else if (payType == 2) {
                            System.out.print("Enter Card Number (12+ digits): ");
                            paid = order.pay(sc.next());
                        } else {
                            System.out.println("Invalid payment method.");
                        }

                        if (paid) {
                            choice = 0;
                        }
                    }
                    break;
                case 6:
                    if (menuCount >= menu.length) {
                        System.out.println("Menu is full!");
                        break;
                    }
                    System.out.print("Type (1. Food, 2. Drink): ");
                    int type = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.print("Item Name: ");
                    String itemName = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    if (type == 1) {
                        System.out.print("Is it spicy? (1. Yes, 2. No): ");
                        boolean spicy = (sc.nextInt() == 1);
                        menu[menuCount] = new Food(itemName, price, spicy);
                        menuCount++;
                        System.out.println("Food added to menu!");
                    } else if (type == 2) {
                        sc.nextLine();
                        System.out.print("Size (Small/Medium/Large): ");
                        String size = sc.nextLine();
                        menu[menuCount] = new Drink(itemName, price, size);
                        menuCount++;
                        System.out.println("Drink added to menu!");
                    } else {
                        System.out.println("Invalid type!");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }

    public static void showMenu(MenuItem[] menu, int count) {
        System.out.println("\n--- Menu ---");
        for (int i = 0; i < count; i++) {
            System.out.print((i + 1) + ". ");
            menu[i].displayInfo();
        }
    }
}