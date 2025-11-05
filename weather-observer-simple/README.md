# Weather Station — Observer Pattern Assignment
Author: Akhit Shugyla

## Overview
This is a simple Java project demonstrating the **Observer Pattern** using a Weather Station example.
It follows Clean Code principles and is easy to explain during defense.

## How to open in IntelliJ
1. Download and unzip the project.
2. In IntelliJ IDEA: **File → Open...** → choose this folder.
3. Run `Main.java` directly.

## Defense Script (short)
- **WeatherData:** Manages data and notifies observers.
- **CurrentConditionsDisplay:** Shows current temperature and humidity.
- **StatisticsDisplay:** Shows average, min, and max temperature.
- **ForecastDisplay:** Predicts weather changes based on pressure.
- **Main:** Demonstrates how pattern works dynamically.

## Run manually
```bash
cd src
javac *.java
java Main
```