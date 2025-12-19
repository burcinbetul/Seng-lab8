public class Orange extends Citrus{
    int sweetnessLevel;

    public Orange(String name,double calories,double vitaminCmg,int sweetnessLevel){
        super(name, calories,vitaminCmg);
        this.sweetnessLevel = sweetnessLevel;
    }

    public void describe(){
        super.describe();
        System.out.println("Sweetness level: " + sweetnessLevel);
    }
}

