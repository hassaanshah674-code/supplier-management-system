import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PurchaseManager manager = new PurchaseManager();

        int choice;

        do {
            System.out.println("\n===== Purchase Management System =====");
            System.out.println("1. Add Supplier");
            System.out.println("2. View All Suppliers");
            System.out.println("3. Search Supplier By ID");
            System.out.println("4. Add Order");
            System.out.println("5. View All Orders");
            System.out.println("6. Record Goods Received");
            System.out.println("7. Record Payment Made");
            System.out.println("8. Show Unpaid Orders");
            System.out.println("9. Show Received Goods Report");
            System.out.println("10. Save Data");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                sc.next();
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Supplier ID: ");
                    String supplierId = sc.nextLine();

                    System.out.print("Enter Supplier Name: ");
                    String supplierName = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    Supplier supplier = new Supplier(supplierId, supplierName, phone, email, address);
                    manager.addSupplier(supplier);
                    break;

                case 2:
                    manager.viewAllSuppliers();
                    break;

                case 3:
                    System.out.print("Enter Supplier ID to search: ");
                    String searchSupplierId = sc.nextLine();

                    Supplier foundSupplier = manager.findSupplierById(searchSupplierId);
                    if (foundSupplier != null) {
                        System.out.println(foundSupplier);
                    } else {
                        System.out.println("Supplier not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Order ID: ");
                    String orderId = sc.nextLine();

                    System.out.print("Enter Supplier ID: ");
                    String orderSupplierId = sc.nextLine();

                    System.out.print("Enter Item Name: ");
                    String itemName = sc.nextLine();

                    int quantity;
                    do {
                        System.out.print("Enter Quantity: ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Invalid input. Enter a whole number: ");
                            sc.next();
                        }
                        quantity = sc.nextInt();
                        sc.nextLine();
                    } while (quantity <= 0);

                    double pricePerUnit;
                    do {
                        System.out.print("Enter Price Per Unit: ");
                        while (!sc.hasNextDouble()) {
                            System.out.print("Invalid input. Enter a valid price: ");
                            sc.next();
                        }
                        pricePerUnit = sc.nextDouble();
                        sc.nextLine();
                    } while (pricePerUnit <= 0);

                    System.out.print("Enter Order Date: ");
                    String orderDate = sc.nextLine();

                    Order order = new Order(orderId, orderSupplierId, itemName, quantity, pricePerUnit, orderDate);
                    manager.addOrder(order);
                    break;

                case 5:
                    manager.viewAllOrders();
                    break;

                case 6:
                    System.out.print("Enter Order ID: ");
                    String receivedOrderId = sc.nextLine();

                    System.out.print("Enter Received Date: ");
                    String receivedDate = sc.nextLine();

                    manager.recordGoodsReceived(receivedOrderId, receivedDate);
                    break;

                case 7:
                    System.out.print("Enter Order ID: ");
                    String paidOrderId = sc.nextLine();

                    System.out.print("Enter Payment Date: ");
                    String paymentDate = sc.nextLine();

                    manager.recordPaymentMade(paidOrderId, paymentDate);
                    break;

                case 8:
                    manager.showUnpaidOrders();
                    break;

                case 9:
                    manager.showReceivedGoodsReport();
                    break;

                case 10:
                    manager.saveAllData();
                    break;

                case 11:
                    manager.saveAllData();
                    System.out.println("Data saved. Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 11);

        sc.close();
    }
}
