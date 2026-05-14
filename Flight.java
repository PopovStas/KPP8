package lab8;

public class Flight {
    private int id;
    private String city;
    private int distance;

    public Flight(int id, String city, int distance) {
        this.id = id;
        this.city = city;
        this.distance = distance;
    }

    public int getId() {
        return id;
    }

    public String getCity() {
        return city;
    }

    public int getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return "Flight{id=" + id +
                ", city='" + city + '\'' +
                ", distance=" + distance + " km}";
    }
}
