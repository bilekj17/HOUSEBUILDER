public class House {
    protected int floors;
    protected String roof;
    protected boolean garage;

    public int getFloors() {return floors;}
    public String getRoof() {return roof;}
    public boolean isGarage() {return garage;}

    @Override
    public String toString() {
        return floors + ", " + roof + ", " + garage;
    }
}
