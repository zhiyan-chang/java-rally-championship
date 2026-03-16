import java.util.List;

/**
 * Main class to demonstrate the Rally Championship Management System.
 */
public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar ogierGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 60.0);
        RallyCar rovanperaGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 58.0);
        RallyCar tanakGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 490, 57.0);
        RallyCar neuvilleGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 490, 56.0);

        Driver ogier = new Driver("Sebastien Ogier", "France", ogierGravelCar);
        Driver rovanpera = new Driver("Kalle Rovanpera", "Finland", rovanperaGravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", tanakGravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", neuvilleGravelCar);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult rallyFinland = new RallyRaceResult("Rally Finland", "Jyvaskyla");
        rallyFinland.recordResult(ogier, 1, 25);
        rallyFinland.recordResult(tanak, 2, 18);
        rallyFinland.recordResult(rovanpera, 3, 15);
        rallyFinland.recordResult(neuville, 4, 12);
        manager.addRaceResult(rallyFinland);

        ogier.setCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 12.0));
        rovanpera.setCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 13.0));
        tanak.setCar(new AsphaltCar("Hyundai", "i20 N Rally1", 490, 11.5));
        neuville.setCar(new AsphaltCar("Hyundai", "i20 N Rally1", 490, 12.5));

        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally", "Monaco");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();
        for (int i = 0; i < standings.size(); i++) {
            System.out.println((i + 1) + ". " + standings.get(i));
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.findLeadingDriver();
        System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.findMostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " +
                ChampionshipManager.calculateTotalChampionshipPoints());

        System.out.println("\n===== RACE RESULTS =====");
        rallyFinland.printResults();
        monteCarlo.printResults();

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        RallyCar demoGravel = new GravelCar("Ford", "Puma Rally1", 480, 65.0);
        RallyCar demoAsphalt = new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 11.0);
        System.out.println("Gravel Car Performance: " + demoGravel.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + demoAsphalt.calculatePerformance());
    }
}