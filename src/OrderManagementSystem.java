import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class OrderManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Order> orders = new ArrayList<Order>();

        System.out.println("Enter Order ID: ");
        String orderID = sc.nextLine();

        System.out.println("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.println("Enter Product Name: ");
        String productName = sc.nextLine();

        System.out.println("Enter Price: ");
        double price = sc.nextDouble();

        System.out.println("Enter Quantity: ");
        int quantity = sc.nextInt();

        Order order = new Order();
            order.setOrderID(orderID);
            order.setCustomerName(customerName);
            order.setProductName(productName);
            order.setPrice(price);
            order.setQuantity(quantity);

            orders.add(order);

        System.out.println("OrderID: " + order.getOrderID());
        System.out.println("Customer Name: " + order.getCustomerName());
        System.out.println("Product Name: " + order.getProductName());
        System.out.println("Price: " + order.getPrice());
        System.out.println("Quantity: " + order.getQuantity());
        System.out.println("Total Price: " + order.getTotalPrice());
    }
}
