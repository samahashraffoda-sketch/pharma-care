
import java.util.ArrayList;
import java.util.HashMap;

public class Pharmacy{
    private final  HashMap<Integer, Medicine> Medicines;
    public Pharmacy(){
        Medicines = new HashMap<>();
    }

    //new product
    public boolean addMedicine(Medicine medicine){
        if(Medicines.containsKey(medicine.getSKU())){
            return false ;
        }
        Medicines.put(medicine.getSKU(), medicine);
        return true;
    }

    //search product
    public Medicine searchMedicine(int sku){
        return Medicines.get(sku);
    }

    //delete product
    public boolean deleteMedicine(int sku){
        if(Medicines.containsKey(sku)){
            Medicines.remove(sku);
            return true;
        }
        return false;
    }

    //update product
    public boolean updateMedicine(int sku, String expiryDate, double price, int quantity, String name){
        Medicine medicine = Medicines.get(sku);
        if(medicine != null){
            medicine.setQuantity(quantity);
            medicine.setPrice(price);
            medicine.setExpiryDate(expiryDate);
            medicine.setName(name);
            return true;
        }
        return false;
    }

    //display all products
    public ArrayList<Medicine>getAllMedicines(){
        return new ArrayList<>(Medicines.values());
    }

    //sell product
    public double sellMedicine(int id,int amount){
        Medicine medicine = Medicines.get(id);

        if(medicine ==  null  || amount <=0){
            return -1;
        }
        if(medicine.getQuantity() < amount){
            return -1;
        }
        medicine.setQuantity(medicine.getQuantity() - amount);

        return medicine.getPrice() * amount;
    }
}