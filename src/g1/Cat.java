package g1;

public class Cat extends Pet{
    protected Cat(){
        super("мяу", 4);
    }

    public void catchMouse(){
        System.out.println("Поймала мышку!");
    }
}