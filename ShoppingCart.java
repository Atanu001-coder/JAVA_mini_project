import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

class Item {

    // Fields are private (encapsulation) 
    private String name;
    private int quantity;
    private double price;

    public Item(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalPrice() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return "Item Name: " + name + ", Quantity: " + quantity
                + ", Price per unit: " + price + ", Total Price: " + getTotalPrice();
    }

}


public class ShoppingCart {

    // Finding an existing item in the cart 
    private static Item findItem(LinkedList<Item> cart, String name) {
        for (Item item : cart) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    public static void main(String[] args) {

        LinkedList<Item> cart = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        // Available coupon codes and their discount rates
        Map<String, Double> coupons = new HashMap<>();
        coupons.put("SAVE10", 0.10);
        coupons.put("SAVE20", 0.20);
        coupons.put("WELCOME5", 0.05);


        // Tracks the currently applied coupon, if any
        String appliedCouponCode = null;
        double appliedDiscountRate = 0.0;

        System.out.println("---------------------------------");
        System.out.println();
        System.out.println("** Shopping Cart Mini Project **");
        System.out.println();
        System.out.println("---------------------------------");

        while (true) {
            
            //User Instruction Menu
            System.out.println("Shopping Cart Menu");
            System.out.println("1. Add item to cart");
            System.out.println("2. Remove item from cart");
            System.out.println("3. Update quantity and price");
            System.out.println("4. View first added item");
            System.out.println("5. View last added item");
            System.out.println("6. View all items and Total bill");
            System.out.println("7. Sort items");
            System.out.println("8. Apply discount / coupon code");
            System.out.println("9. Clear the cart");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            // Choice based operations
            switch (choice) {

                case 1:
                    System.out.println("Enter ItemName to add:");
                    String itemName = sc.nextLine();
                    System.out.println("Enter quantity of item:");
                    int itemQuantity = sc.nextInt();
                    System.out.println("Enter price of item per unit:");
                    double itemPrice = sc.nextDouble();
                    sc.nextLine();

                    // Merging with existing item instead of creating a duplicate entry
                    Item existing = findItem(cart, itemName);
                    if (existing != null) {
                        existing.setQuantity(existing.getQuantity() + itemQuantity);
                        existing.setPrice(itemPrice); 
                        System.out.println(itemName + " already in cart. Quantity updated to "
                                + existing.getQuantity() + ".");
                    } 
                    else {
                        cart.add(new Item(itemName, itemQuantity, itemPrice));
                        System.out.println(itemName + " added to cart.");
                    }
                    break;

                case 2:
                    System.out.println("Enter ItemName to remove:");
                    String removeItem = sc.nextLine();
                    boolean removed = cart.removeIf(item -> item.getName().equalsIgnoreCase(removeItem));
                    if (removed) {
                        System.out.println(removeItem + " removed from cart.");
                    } 
                    else {
                        System.out.println(removeItem + " not found in cart.");
                    }
                    break;

                case 3:
                    System.out.println("Enter ItemName to update:");
                    String updateItem = sc.nextLine();
                    boolean isFound = false;
                    for (Item item : cart) {
                        if (item.getName().equalsIgnoreCase(updateItem)) {
                            System.out.println("Enter new quantity:");
                            item.setQuantity(sc.nextInt());
                            System.out.println("Enter new price per unit:");
                            item.setPrice(sc.nextDouble());
                            sc.nextLine();
                            System.out.println(updateItem + " updated in cart.");
                            isFound = true;
                            break;
                        }
                    }
                    if (!isFound) {
                        System.out.println(updateItem + " not found in cart.");
                    }
                    break;

                case 4:
                    if (!cart.isEmpty()) {
                        System.out.println("First added item: " + cart.getFirst());
                    } 
                    else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 5:
                    if (!cart.isEmpty()) {
                        System.out.println("Last added item: " + cart.getLast());
                    } 
                    else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 6:
                    if (!cart.isEmpty()) {
                        double totalBill = 0;
                        for (Item item : cart) {
                            System.out.println(item);
                            totalBill += item.getTotalPrice();
                        }
                        System.out.println("Subtotal: " + totalBill);

                        if (appliedCouponCode != null) {
                            double discountAmount = totalBill * appliedDiscountRate;
                            double finalTotal = totalBill - discountAmount;
                            System.out.println("Coupon applied: " + appliedCouponCode
                                    + " (" + (int) (appliedDiscountRate * 100) + "% off)");
                            System.out.println("Discount amount: " + discountAmount);
                            System.out.println("Total bill after discount: " + finalTotal);
                        } 
                        else {
                            System.out.println("Total bill: " + totalBill);
                        }
                    } 
                    else {
                        System.out.println("Cart is empty.");
                    }
                    break;

                case 7:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty. Nothing to sort.");
                        break;
                    }
                    
                    System.out.println("Sort by:");
                    System.out.println("1. Name (A-Z)");
                    System.out.println("2. Price (Low to High)");
                    System.out.println("3. Price (High to Low)");
                    System.out.println("4. Quantity (Low to High)");
                    System.out.println("5. Quantity (High to Low)");
                    System.out.print("Enter your choice: ");
                    int sortChoice = sc.nextInt();
                    sc.nextLine();

                    switch (sortChoice) {
                        case 1:
                            cart.sort(Comparator.comparing(Item::getName, String.CASE_INSENSITIVE_ORDER));
                            break;
                        case 2:
                            cart.sort(Comparator.comparingDouble(Item::getPrice));
                            break;
                        case 3:
                            cart.sort(Comparator.comparingDouble(Item::getPrice).reversed());
                            break;
                        case 4:
                            cart.sort(Comparator.comparingInt(Item::getQuantity));
                            break;
                        case 5:
                            cart.sort(Comparator.comparingInt(Item::getQuantity).reversed());
                            break;
                        default:
                            System.out.println("Invalid sort option.");
                            break;
                    }

                    if (sortChoice >= 1 && sortChoice <= 5) {
                        System.out.println("Cart sorted. Current order:");
                        for (Item item : cart) {
                            System.out.println(item);
                        }
                    }
                    break;

                case 8:
                    System.out.println("Available coupons: SAVE10 (10% off), SAVE20 (20% off), WELCOME5 (5% off)");
                    System.out.println("Enter coupon code (or type CLEAR to remove an applied coupon):");
                    String couponInput = sc.nextLine().trim().toUpperCase();

                    if (couponInput.equals("CLEAR")) {
                        appliedCouponCode = null;
                        appliedDiscountRate = 0.0;
                        System.out.println("Coupon removed.");
                    } 
                    else if (coupons.containsKey(couponInput)) {
                        appliedCouponCode = couponInput;
                        appliedDiscountRate = coupons.get(couponInput);
                        System.out.println("Coupon " + couponInput + " applied ("
                                + (int) (appliedDiscountRate * 100) + "% off).");
                    } 
                    else {
                        System.out.println("Invalid coupon code.");
                    }
                    break;

                case 9:
                    cart.clear();
                    System.out.println("Cart cleared.");
                    break;

                case 10:
                    System.out.println("Exiting... Thank you for shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
}