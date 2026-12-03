import java.util.ArrayList;
import java.util.List;

public class WeatherStation implements Subject {

    private double temperature;
    private double humidity;
    private double pressure;

    private List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : new ArrayList<>(observers)) {
            if (observers.contains(observer)) {
                observer.update(temperature, humidity, pressure);
            }
        }
    }

    public void setMeasurements(double temperature,
                                double humidity,
                                double pressure) {

        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;

        notifyObservers();
    }
}