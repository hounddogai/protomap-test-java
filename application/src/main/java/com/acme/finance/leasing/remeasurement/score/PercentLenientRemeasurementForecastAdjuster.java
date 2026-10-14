package com.acme.finance.leasing.remeasurement.score;

public record PercentLenientRemeasurementForecastAdjuster(double percent) implements LenientRemeasurementForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientRemeasurementForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
