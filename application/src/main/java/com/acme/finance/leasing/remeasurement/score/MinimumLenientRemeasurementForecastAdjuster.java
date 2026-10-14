package com.acme.finance.leasing.remeasurement.score;

public record MinimumLenientRemeasurementForecastAdjuster(double minimum) implements LenientRemeasurementForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientRemeasurementForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
