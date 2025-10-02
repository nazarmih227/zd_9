package g1;

public class Hamster extends Pet{
    protected Hamster(){
        super("хомяк", 4);
    }

    public void hideFood(){
        System.out.println("Вся еда — в щёчках!");
    }
}