public class Centipede {
    private int quantityLegs =1;
    private int currentlyLeg =1;

    public Centipede(int quantityLegs){
    }

    public boolean isLegs(int leg){
        return (leg>=1 && leg<=quantityLegs) && leg == currentlyLeg;
    }

    public int turnLeg(){
        currentlyLeg = currentlyLeg%quantityLegs +1;
        return currentlyLeg;
    }

    public int getCurrentlyLeg(){
        return currentlyLeg;
    }
}
