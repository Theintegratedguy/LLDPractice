package Factory;

public class Main {
    public static void main(String[] args) {
        Logistics road = new RoadLogistics();
        Logistics sea = new SeaLogistics();

        road.planDelivery();
        sea.planDelivery();
    }
}

abstract class Logistics{
    // the idea is for all the functions to follow a standard template. And this is the template:
    protected abstract Transport createTransport();   // factory method

    public void planDelivery(){
        createTransport().deliver();
    }
}

class RoadLogistics extends Logistics {
    @Override
    protected Transport createTransport(){
        return new Truck();
    }
}

class SeaLogistics extends Logistics {
    @Override
    protected Transport createTransport(){
        return new Ship();
    }
}

class Truck implements Transport{
    public void deliver(){
        System.out.println("shipping via road");
    }
}

class Ship implements Transport{
    public void deliver(){
        System.out.println("shipping via ship");
    }
}
