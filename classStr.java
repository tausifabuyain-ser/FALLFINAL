class Bicyle{
    private int cadence;
    private int gear;
    private int speed;



    public Bicyle(int cadence,int gear,int speed){
        this.cadence=cadence;
        this.gear=gear;
        this.speed=speed;
    }

    public int getCadence(){
       return cadence;

    }

    public void setCadence(int newCadence){
        cadence = newCadence;
    }

    public int getGear(){
        return gear;
    }

    public void setGear(int newGear){
        gear = newGear;
    }

    public int getSpeed(){
        return speed;
    }
    public void setSpeed(int getSpeed){
        speed = getSpeed;
    }



    public void applyBreak(int decrement){
        speed -= decrement;
    }

    public void speedUp(int increment){
        speed += increment;
    }
}



public class classStr {

    public static void main(String[] args) {
        Bicyle ob = new Bicyle(40, 70, 100);
        System.out.println(ob.getSpeed());
        ob.applyBreak(30);
        System.out.println(ob.getSpeed());
        
        ob.speedUp(20);

        System.out.println(ob.getSpeed());
       
        


    }
    
}
