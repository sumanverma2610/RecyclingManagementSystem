package RecyclingManagementSystem;
import java.io.Serializable;
import java.time.LocalDate;

public class RecyclingEvent implements Serializable {
    private String materialType;
    private double weight;
    private LocalDate date;
    private int ecoPoints;

    public RecyclingEvent(String materialType, double weight, LocalDate date) {
        this.materialType = materialType;
        this.weight = weight;
        this.date = date;
        this.ecoPoints = (int)(weight * 10); // 10 points per kg
    }

    public String getMaterialType() { return materialType; }
    public double getWeight() { return weight; }
    public LocalDate getDate() { return date; }
    public int getEcoPoints() { return ecoPoints; }

    @Override
    public String toString() {
        return materialType + " | " + weight + "kg | Date: " + date +
                " | Points: " + ecoPoints;
    }
}