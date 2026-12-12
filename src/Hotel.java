import java.util.Objects;

public class Hotel extends Building implements  Comparable < Hotel >  {
    private int noOfRooms;

    public Hotel(String address, int noOfFloors, int noOfRooms) {
        super(address, noOfFloors);
        this.noOfRooms = noOfRooms;
    }

    public int getNoOfRooms() {
        return noOfRooms;
    }

    public void setNoOfRooms(int noOfRooms) {
        this.noOfRooms = noOfRooms;
    }


    @Override
    public String toString() {
        return super.toString() +
                ", noOfRooms= " + noOfRooms ;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass())
            return false;

        Hotel hotel = (Hotel) obj;

        return Objects.equals(getAddress(), hotel.getAddress())
                && getNoOfFloors() == hotel.getNoOfFloors()
                && getNoOfRooms() == hotel.getNoOfRooms();
    }

    @Override
    public int compareTo(Hotel hot) {
        if (this.getNoOfFloors() > hot.getNoOfFloors()) {
            return 1;
        }else if (this.getNoOfFloors() < hot.getNoOfFloors()){
            return -1;
        }else{
            return 0;
        }
    }
}
