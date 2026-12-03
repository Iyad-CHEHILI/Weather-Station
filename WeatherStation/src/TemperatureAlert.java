public class TemperatureAlert implements Observer {

    @Override
    public void update(double temperature,
                       double humidity,
                       double pressure) {

        checkTemperature(temperature);
    }

    public void checkTemperature(double temperature) {

        if (temperature > 30) {

            System.out.println(
                    "WARNING: High temperature: "
                            + temperature + " °C"
            );
        }
    }
}