public class ManualBuilder implements IHouseBuilder{
    private StringBuilder sb;

    @Override
    public void reset() {
        sb = new StringBuilder("== House Builder ==\n");
    }

    @Override
    public void setFloors(int floors) {
        sb.append(floors).append("\n");
    }

    @Override
    public void setRoof(String roof) {
        sb.append(roof).append("\n");
    }

    @Override
    public void setGarage(boolean garage) {
        sb.append(garage).append("\n");
    }

    public Manual getResult(){
        Manual manual = new Manual();
        manual.text = sb.toString();
        return manual;
    }
}
