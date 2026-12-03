public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        WeatherStation station = new WeatherStation();

        CurrentConditionsDisplay display =
                new CurrentConditionsDisplay();

        TemperatureAlert alert =
                new TemperatureAlert();

        // Subscribe observers
        station.subscribe(display);
        station.subscribe(alert);

        // Manual tests
        System.out.println("--- First measurement ---");
        station.setMeasurements(24.5, 65, 1013.2);

        System.out.println("\n--- Second measurement ---");
        station.setMeasurements(32.4, 52, 1008.7);

        station.unsubscribe(display);

        System.out.println("\n--- Third measurement ---");
        station.setMeasurements(35.2, 48, 1005.3);

        // Automatic measurements
        station.subscribe(display);
        station.subscribe(alert);

        // Optional statistics observer
        TemperatureStatistics statistics =
                new TemperatureStatistics();

        station.subscribe(statistics);

        WeatherDataGenerator generator =
                new WeatherDataGenerator();

        System.out.println("\n--- Automatic measurements ---");

        while (true) {

            double[] values = generator.getValues();

            station.setMeasurements(
                    values[0],
                    values[1],
                    values[2]
            );

            System.out.println();

            Thread.sleep(1000);
        }
    }
}