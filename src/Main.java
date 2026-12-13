
import java.util.ArrayList;
import java.util.Scanner;

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
                Scanner input = new Scanner(System.in);


                List<Vehicle> rentedVehicles = new ArrayList<>();


                int choice;
                do {
                    System.out.println("Vehicle Rental System");
                    System.out.println("1. Rent a Car");
                    System.out.println("2. Rent a Bike");
                    System.out.println("3. Rent a Truck");
                    System.out.println("4. view Rented Vehicles");
                    System.out.println("5. Exit");
                    System.out.println("Enter your choice");
                    choice= input.nextInt();



         switch (choice) {

            case 1:
                System.out.println("Enter car model");
                input.nextLine();
                String model = input.nextLine();
                System.out.println("Enter rental days");
                int days = input.nextInt();


                Car c1 = new Car(days, model);
                c1.displayDetails();
                rentedVehicles.add(c1);


                break;

            case 2:
                System.out.println("Enter the Brand");
                input.nextLine();
                String brand = input.nextLine();
                System.out.println("Enter rental hours");
                int hour = input.nextInt();


                Bike b1 = new Bike(brand, hour);
                b1.displayDetails();
                rentedVehicles.add(b1);

                break;

            case 3:
                System.out.println("Enter the type");
                input.nextLine();
                String type = input.nextLine();
                System.out.println("Enter a number of week you need");
                int week = input.nextInt();


                Truck t1 = new Truck(type, week);
                t1.displayDetails();

                rentedVehicles.add(t1);


                break;

            case 4:
                System.out.println("Rented vehicles");
                for(int i =0; i<rentedVehicles.size();i++){
                    rentedVehicles.get(i).displayDetails();
                    System.out.println();
                }

                break;

            case 5:

                break;

            default:
                System.out.println("Invalid input choice a number from 1 to 5");
        }
                System.out.println();


        }while (choice != 5);
            System.out.println("Thank you for using the Vehicle Rental System");





}// end main
