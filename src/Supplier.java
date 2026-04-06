import java.io.Serializable;

public class Supplier implements Serializable {
    private String supplierId;
    private String supplierName;
    private String phone;
    private String email;
    private String address;

    public Supplier(String supplierId, String supplierName, String phone, String email, String address) {
        this.supplierId = supplierId;
        this.supplierName = supplierName;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Supplier ID: " + supplierId +
                "\nName: " + supplierName +
                "\nPhone: " + phone +
                "\nEmail: " + email +
                "\nAddress: " + address + "\n";
    }
}