public class StatisticsDisplay implements Observer, DisplayElement {
    private float maxTemp = Float.MIN_VALUE;
    private float minTemp = Float.MAX_VALUE;
    private float sumTemp = 0;
    private int readings = 0;
    private final Subject weatherData;

    public StatisticsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        this.weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        readings++;
        sumTemp += temperature;
        if (temperature > maxTemp) maxTemp = temperature;
        if (temperature < minTemp) minTemp = temperature;
        display();
    }

    @Override
    public void display() {
        float avg = (readings == 0) ? 0 : (sumTemp / readings);
        System.out.printf("Stats -> Avg: %.1f°C, Max: %.1f°C, Min: %.1f°C%n", avg, maxTemp, minTemp);
    }
}