import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class OrderManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Order> orders = new ArrayList<Order>();


        System.out.println("Please Enter 1) Add Order 2) Update Order 3) List Order 4) Exit: ");
        int feature = sc.nextInt();

        if (feature == 1) {

            System.out.println("How Many Orders Would You Like To Enter: ");
            int totalOrders = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < totalOrders; i++) {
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

                System.out.println("\nOrderID: " + order.getOrderID());
                System.out.println("Customer Name: " + order.getCustomerName());
                System.out.println("Product Name: " + order.getProductName());
                System.out.println("Price: " + order.getPrice());
                System.out.println("Quantity: " + order.getQuantity());
                System.out.println("Total Price: " + order.getTotalPrice());
                return;
            }
        } else if (feature == 2) {
            System.out.println("Please Enter OrderID: ");
            String orderID = sc.nextLine();

            if (orderID == orderID) {
                System.out.println("You Can Now Change Your Details");

                System.out.println("Enter New Customer Name: ");
                String customerName = sc.nextLine();

                System.out.println("Enter New Product Name: ");
                String productName = sc.nextLine();

                System.out.println("Enter New Price: ");
                double price = sc.nextDouble();

                System.out.println("Enter New Quantity: ");
                int quantity = sc.nextInt();

                Order order = new Order();
                order.setOrderID(orderID);
                order.setCustomerName(customerName);
                order.setProductName(productName);
                order.setPrice(price);
                order.setQuantity(quantity);

                orders.add(order);

                System.out.println("\nOrder Successfully Updated");
                return;
            } else {
                System.out.println("Invalid Input, Try Again");
                return;
            }
        } else if (feature == 3) {
            System.out.println("\n---Order Management System ---");
            for(Order order : orders) {
                System.out.println("\nOrderID: " + order.getOrderID());
                System.out.println("Customer Name: " + order.getCustomerName());
                System.out.println("Product Name: " + order.getProductName());
                System.out.println("Price: " + order.getPrice());
                System.out.println("Quantity: " + order.getQuantity());
                System.out.println("Total Price: " + order.getTotalPrice());
            }
            return;
        } else if (feature == 4) {

        }
    }
}
