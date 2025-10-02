package g1;

public class Dog extends Pet{
    protected Dog(){
        super("гав", 4);
    }

    public void bringStick(){
        System.out.println("Принёс палочку, как хороший мальчик!");
    }
}