public class Fruit {
    String name;
    double calories;

    public Fruit(String name,double calories){
        this.name = name;
        this.calories = calories;
    }

    public String getInfo(){
        return "Name: " + name + " ,Calories: " + calories;
    }

    public void describe(){
        System.out.println(getInfo());
        System.out.println("This is a fruit");
    }
}
