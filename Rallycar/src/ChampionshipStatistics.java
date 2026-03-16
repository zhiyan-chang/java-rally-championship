import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Static utility class for championship statistics.
 */
public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return 0.0;
        }

        int total = 0;
        for (Driver driver : drivers) {
            total += driver.getTotalPoints();
        }
        return (double) total / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            countryPoints.put(
                driver.getCountry(),
                countryPoints.getOrDefault(driver.getCountry(), 0) + driver.getTotalPoints()
            );
        }

        String bestCountry = "";
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int getTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}