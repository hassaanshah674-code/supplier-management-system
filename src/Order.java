import java.io.Serializable;

public class Order implements Serializable {
    private String orderId;
    private String supplierId;
    private String itemName;
    private int quantity;
    private double pricePerUnit;
    private double totalAmount;
    private String orderDate;
    private boolean received;
    private String receivedDate;
    private boolean paid;
    private String paymentDate;

    public Order(String orderId, String supplierId, String itemName, int quantity, double pricePerUnit, String orderDate) {
        this.orderId = orderId;
        this.supplierId = supplierId;
        this.itemName = itemName;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.totalAmount = quantity * pricePerUnit;
        this.orderDate = orderDate;
        this.received = false;
        this.receivedDate = "Not received";
        this.paid = false;
        this.paymentDate = "Not paid";
    }

    public String getOrderId() {
        return orderId;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public boolean isReceived() {
        return received;
    }

    public String getReceivedDate() {
        return receivedDate;
    }

    public boolean isPaid() {
        return paid;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void recordGoodsReceived(String receivedDate) {
        this.received = true;
        this.receivedDate = receivedDate;
    }

    public void recordPaymentMade(String paymentDate) {
        this.paid = true;
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "Order ID: " + orderId +
                "\nSupplier ID: " + supplierId +
                "\nItem Name: " + itemName +
                "\nQuantity: " + quantity +
                "\nPrice Per Unit: " + pricePerUnit +
                "\nTotal Amount: " + totalAmount +
                "\nOrder Date: " + orderDate +
                "\nReceived: " + (received ? "Yes" : "No") +
                "\nReceived Date: " + receivedDate +
                "\nPaid: " + (paid ? "Yes" : "No") +
                "\nPayment Date: " + paymentDate + "\n";
    }
}