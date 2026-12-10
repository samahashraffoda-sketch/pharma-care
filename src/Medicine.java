public class Medicine{
    //Attributes
    private final int sku;
    private int quantity;
    private double price;
    private String name;
    private String expiryDate;

    //Constructor
public Medicine(int sku ,String name ,double price,int quantity,String expiryDate){
    this.expiryDate = expiryDate;
    this.sku = sku;
    this.name = name;
    this.price = price;
    this.quantity = quantity;
}

public int getSKU() {
    return sku;
}
    public void setSKU(int sku) {
    }
    public String getName() {
        return name;
    }   
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String getExpiryDate() {
        return expiryDate;
    }
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

   
}