public class Car implements Vehicle {

    private int days;
    private String model;


    public Car(int days, String model) {
        this.days = days;
        this.model = model;

    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @Override
    public double calculateRentalCost() {
        return days * 50;
    }

    @Override
    public void displayDetails() {

        System.out.println("Rental details: \n" + "Car Model: "+model+"\nDaily rental rate: $50.0 \n" + "Rental cost: $"+ calculateRentalCost());

    }
}