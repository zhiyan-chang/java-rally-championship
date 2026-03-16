import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Concrete implementation of a rally race result.
 */
public class RallyRaceResult implements RaceResult {
    private static int totalRaces = 0;

    private String raceName;
    private String location;
    private Map<Integer, Driver> results;
    private Map<Driver, Integer> driverPoints;

    public RallyRaceResult(String raceName, String location) {
        this.raceName = raceName;
        this.location = location;
        this.results = new LinkedHashMap<>();
        this.driverPoints = new HashMap<>();
        totalRaces++;
    }

    public String getRaceName() {
        return raceName;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        results.put(position, driver);
        driverPoints.put(driver, points);
        driver.addPoints(points);
    }

    @Override
    public int getPointsForDriver(Driver driver) {
        return driverPoints.getOrDefault(driver, 0);
    }

    @Override
    public Map<Integer, Driver> getResults() {
        return results;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }

    public void printResults() {
        System.out.println("Race: " + raceName + " (" + location + ")");
        for (Map.Entry<Integer, Driver> entry : results.entrySet()) {
            int position = entry.getKey();
            Driver driver = entry.getValue();
            int points = getPointsForDriver(driver);
            System.out.println(" Position " + position + ": " + driver.getName() + " - " + points + " points");
        }
    }
}