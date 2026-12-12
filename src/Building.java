public abstract class Building {

    private String address;
    private int noOfFloors;

    public Building() {
    }

    public Building(String address, int noOfFloors) {
        this.address = address;
        this.noOfFloors = noOfFloors;
    }

    public int getNoOfFloors() {
        return noOfFloors;
    }

    public void setNoOfFloors(int noOfFloors) {
        this.noOfFloors = noOfFloors;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Building " +
                "address= '" + address + '\'' +
                ", noOfFloors= " + noOfFloors;
    }
}
