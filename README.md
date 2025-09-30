# GPS Trip Data Analysis

This project processes and analyzes GPS data from a trip log. The dataset, contained in `triplog.csv`, includes time, latitude, and longitude points from a 3-day journey. The primary goal is to transform this raw data into useful metrics like total distance traveled and average speed.

The core of the project is the `TripPoint.java` class, which models each data point and provides methods for data aggregation and analysis.

## The `TripPoint` Class

The `TripPoint` class structure is shown below. It encapsulates individual data points and includes static methods for processing the entire trip log.

<img src=./resources/UML.PNG width=50% height=50%>

Feel free to add your own helper methods as needed. 

## Key Methods

### Constructors

`TripPoint(int time, double lat, double lon)`: Initializes a `TripPoint` object with a timestamp (in minutes), latitude, and longitude.

### Getters

`getTime()`: Returns the time for a trip point.

`getLat()`: Returns the latitude for a trip point.

`getLon()`: Returns the longitude for a trip point.

`getTrip()`: Returns a copy of the `trip` ArrayList, which contains all `TripPoint` objects from the dataset.

### Data Processing

`readFile(String filename)`: Reads data from the specified CSV file (e.g., `triplog.csv`), creates a `TripPoint` object for each row, and populates the static `trip` ArrayList.

`totalTime()`: Calculates and returns the total duration of the trip in hours.

## Distance Calculation

To calculate the distance between two GPS coordinates, this project uses the Haversine formula.

### The Haversine Formula

The [Haversine formula](https://en.wikipedia.org/wiki/Haversine_formula) is a common method for calculating the great-circle distance between two points on a sphere from their longitudes and latitudes.

**Pros:**
1.  Relatively simple to implement.
2.  Computationally efficient, making it suitable for large datasets.

**Cons:**
1.  Assumes a perfectly spherical Earth, which introduces minor inaccuracies as the Earth is an oblate spheroid.
2.  Does not account for altitude changes.

For the scope of this project, the Haversine formula provides a sufficient approximation of the distance traveled.

### Implemented Distance Methods

`haversineDistance(TripPoint a, TripPoint b)`: Computes and returns the Haversine distance between two `TripPoint` objects in kilometers.

`totalDistance()`: Computes and returns the total distance of the entire trip in kilometers by summing the distances between consecutive points in the `trip` ArrayList.

`avgSpeed(TripPoint a, TripPoint b)`: Returns the average speed between two points in kilometers per hour, regardless of their order.
Note that the data file used in Zybooks is different from the one in GitHub so your solution should be a general solution.

Submit your project before the due date/time. **No late submissions allowed.**
