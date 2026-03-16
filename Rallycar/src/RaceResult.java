import java.util.Map;

/**
 * Interface for race result behavior.
 */
public interface RaceResult {
    void recordResult(Driver driver, int position, int points);
    int getPointsForDriver(Driver driver);
    Map<Integer, Driver> getResults();
}