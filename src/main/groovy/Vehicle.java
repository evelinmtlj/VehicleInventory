import org.junit.validator.ValidateWith;

public class Vehicle {


       private  long vehicleId;
       private  String makeModel;
       private   String vehicleColor;
       private int odometerReading;
       private  float vehiclePrice;






       public Vehicle(long vehicleId, String makeModel,String vehicleColor,int odometerReading, float vehiclePrice){
           this.vehicleId = vehicleId;
           this.makeModel = makeModel;
           this.vehicleColor = vehicleColor;
           this.odometerReading = odometerReading;
           this.vehiclePrice = vehiclePrice;
       }

// getters/setters
       public long getVehicleId(){
           return this.vehicleId;
       }
       public void setVehicleId(long vehicleId){
           this.vehicleId = vehicleId;
       }
       public String getMakeModel(){
           return this.makeModel;
       }
       public void setMakeModel(){
           this.makeModel = makeModel;
       }
       public String getVehicleColor(){
           return this.vehicleColor;
       }
       public void setVehicleColor(){
           this.vehicleColor = vehicleColor;
       }
       public int getOdometerReading(){
           return this.odometerReading;
       }
       public void setOdometerReading(int odometerReading){
           this.odometerReading = odometerReading;
       }
       public float getVehiclePrice(){
           return this.vehiclePrice;
       }
       public void setVehiclePrice(float vehiclePrice){
           this.vehiclePrice = vehiclePrice;
       }



    }



