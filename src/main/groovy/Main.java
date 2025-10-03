import java.util.Scanner;

public class Main {
  public static void main(String[]  args){

      Scanner scanner = new Scanner(System.in);

      Vehicle[] vehicles = new Vehicle[20]; // we are creating an array that holds 20 vehicles


// this is the first 6 vehicles and its id,makemodel,etc
     vehicles [0] = new Vehicle(101121,"ford explorer","red", 45000, 13500);
     vehicles [1] = new Vehicle(10233,"Toyota camry", " Blue", 60000, 11000);
     vehicles [2] = new Vehicle(12222,"Chevrolet Malibu","Black", 50000,97000);
     vehicles [3] = new Vehicle(1555,"Honda civic", "White", 70000,6700);
     vehicles [4] = new Vehicle(10445,"Subaru outback,","Green", 55000,14500);
     vehicles [5] = new Vehicle(101126,"Jeep wrangler", "Yellow",30000,16500);
//loop



      System.out.println("What do you want to do?");
      System.out.println(" 1 - List all vehicles");
      System.out.println(" 2 - Search by make/model");
      System.out.println(" 3 - Search by price range");
      System.out.println(" 4 - Search by color");
      System.out.println(" 5 - Add a vehicle");
      System.out.println(" 6 - Quit");
      System.out.println("Enter your command: ");


        //loop and ask for prompting



}   private static void listAllVehicles(){
      System.out.println("Listing out vehicles .. ..");
    }


}

//