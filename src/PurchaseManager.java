import java.io.*;
import java.util.ArrayList;

public class PurchaseManager {
    private ArrayList<Supplier> suppliers;
    private ArrayList<Order> orders;

    private final String supplierFile = "suppliers.dat";
    private final String orderFile = "orders.dat";

    public PurchaseManager() {
        suppliers = new ArrayList<>();
        orders = new ArrayList<>();
        loadSuppliersFromFile();
        loadOrdersFromFile();
    }

    public void addSupplier(Supplier supplier) {
        if (findSupplierById(supplier.getSupplierId()) != null) {
            System.out.println("Supplier ID already exists.");
            return;
        }
        suppliers.add(supplier);
        System.out.println("Supplier added successfully.");
    }

    public void viewAllSuppliers() {
        if (suppliers.isEmpty()) {
            System.out.println("No suppliers found.");
            return;
        }

        for (Supplier supplier : suppliers) {
            System.out.println(supplier);
            System.out.println("----------------------------");
        }
    }

    public Supplier findSupplierById(String supplierId) {
        for (Supplier supplier : suppliers) {
            if (supplier.getSupplierId().equalsIgnoreCase(supplierId)) {
                return supplier;
            }
        }
        return null;
    }

    public void addOrder(Order order) {
        if (findOrderById(order.getOrderId()) != null) {
            System.out.println("Order ID already exists.");
            return;
        }

        if (findSupplierById(order.getSupplierId()) == null) {
            System.out.println("Supplier does not exist. Add supplier first.");
            return;
        }

        orders.add(order);
        System.out.println("Order added successfully.");
    }

    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        for (Order order : orders) {
            System.out.println(order);
            System.out.println("----------------------------");
        }
    }

    public Order findOrderById(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equalsIgnoreCase(orderId)) {
                return order;
            }
        }
        return null;
    }

    public void recordGoodsReceived(String orderId, String receivedDate) {
        Order order = findOrderById(orderId);

        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

        if (order.isReceived()) {
            System.out.println("Goods already recorded as received.");
            return;
        }

        order.recordGoodsReceived(receivedDate);
        System.out.println("Goods receipt recorded successfully.");
    }

    public void recordPaymentMade(String orderId, String paymentDate) {
        Order order = findOrderById(orderId);

        if (order == null) {
            System.out.println("Order not found.");
            return;
        }

        if (order.isPaid()) {
            System.out.println("Payment already recorded.");
            return;
        }

        order.recordPaymentMade(paymentDate);
        System.out.println("Payment recorded successfully.");
    }

    public void showUnpaidOrders() {
        boolean found = false;

        for (Order order : orders) {
            if (!order.isPaid()) {
                System.out.println(order);
                System.out.println("----------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No unpaid orders found.");
        }
    }

    public void showReceivedGoodsReport() {
        boolean found = false;

        for (Order order : orders) {
            if (order.isReceived()) {
                System.out.println(order);
                System.out.println("----------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No received goods found.");
        }
    }

    public void saveSuppliersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(supplierFile))) {
            oos.writeObject(suppliers);
            System.out.println("Suppliers saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving suppliers: " + e.getMessage());
        }
    }

    public void saveOrdersToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(orderFile))) {
            oos.writeObject(orders);
            System.out.println("Orders saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving orders: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadSuppliersFromFile() {
        File file = new File(supplierFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            suppliers = (ArrayList<Supplier>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading suppliers: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void loadOrdersFromFile() {
        File file = new File(orderFile);
        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            orders = (ArrayList<Order>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading orders: " + e.getMessage());
        }
    }

    public void saveAllData() {
        saveSuppliersToFile();
        saveOrdersToFile();
    }
}