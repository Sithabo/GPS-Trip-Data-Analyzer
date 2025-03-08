import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class TripPoint {
    private double lat;
    private double lon;
    private int time;
    private static ArrayList<TripPoint> trip = new ArrayList<>();

    public TripPoint(int time, double lat, double lon ) {
        this.lat = lat;
        this.lon = lon;
        this.time = time;
    }

    public double getLat() {
        return lat;
    }

    public double getLon() {
        return lon;
    }

    public int getTime() {
        return time;
    }

    public static ArrayList<TripPoint> getTrip() {
        return new ArrayList<>(trip);
    }

    public static void readFile(String filename) {
        trip.clear(); // Clear the trip list before reading the file
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            boolean isFirstLine = true;
            while ((line = br.readLine()) != null) {
                // Skip the header line
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                // parse line
                String[] parts = line.split(",");

                if (parts.length < 3) {
                    System.err.println("Invalid line format: " + line);
                    continue;
                }

                try {
                    double lat = Double.parseDouble(parts[1].trim());
                    double lon = Double.parseDouble(parts[2].trim());
                    int time = Integer.parseInt(parts[0].trim());

                    trip.add(new TripPoint(time, lat, lon));
                } catch (NumberFormatException e) {
                    System.err.println("Error parsing number in line: " + line);
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading the CSV file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void printTrip() {
        for (TripPoint point : trip) {
            System.out.println(point.getLat() + ", " + point.getLon() + ", " + point.getTime());
        }
    }

    public static void main(String[] args) {
        readFile("triplog.csv");
        ArrayList<TripPoint> trip = getTrip();
        System.out.println(trip.size());
        // System.out.println(trip.size());
        // System.out.println(trip.get(trip.size() - 1).getTime());
    }
}
