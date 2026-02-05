//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Director director = new Director();

        HouseBuilder houseBuilder = new HouseBuilder();
        director.buildVilla(houseBuilder);
        System.out.println(houseBuilder.getResult());

        ManualBuilder manualBuilder = new ManualBuilder();
        director.buildVilla(manualBuilder);
        System.out.println(manualBuilder.getResult());


    }
}