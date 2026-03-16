import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton class for managing the rally championship.
 */
public class ChampionshipManager {
    private static ChampionshipManager instance;

    private List<Driver> drivers;
    private List<RaceResult> races;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RaceResult raceResult) {
        races.add(raceResult);
    }

    public List<Driver> getDrivers() {
        return drivers;
    }

    public List<RaceResult> getRaces() {
        return races;
    }

    public static List<Driver> getChampionshipStandings() {
        List<Driver> sortedDrivers = new ArrayList<>(getInstance().drivers);
        sortedDrivers.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return sortedDrivers;
    }

    public static Driver findLeadingDriver() {
        return getChampionshipStandings().get(0);
    }

    public static int calculateTotalChampionshipPoints() {
        int total = 0;
        for (Driver driver : getInstance().drivers) {
            total += driver.getTotalPoints();
        }
        return total;
    }
}