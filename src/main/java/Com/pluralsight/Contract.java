package Com.pluralsight;

public abstract class Contract {
    protected String date;
    protected String customerName;
    protected String customerEmail;
    protected String Vehicle;



    public Contract(String date, String customerName, String customerEmail, Vehicle vehicle) {
        this.date = date;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.Vehicle = vehicle;
    }

    public String getDate() { return date; }
    public String getCustomerName() { return customerName; }
    public String getCustomerEmail() { return customerEmail; }
    public String getVehicle() { return vehicle; }

    public abstract double getTotalPrice();
    public abstract double getMonthlyPayment();
}
