public class Main {
    public static void main(String[] args) {
        WeatherData weatherData = new WeatherData();

        new CurrentConditionsDisplay(weatherData);
        new StatisticsDisplay(weatherData);
        ForecastDisplay forecast = new ForecastDisplay(weatherData);

        weatherData.setMeasurements(25.0f, 65.0f, 1013.1f);
        weatherData.setMeasurements(27.5f, 70.0f, 1012.5f);
        weatherData.setMeasurements(23.8f, 90.0f, 1009.0f);

        weatherData.removeObserver(forecast);
        weatherData.setMeasurements(22.0f, 85.0f, 1008.2f);
    }
}