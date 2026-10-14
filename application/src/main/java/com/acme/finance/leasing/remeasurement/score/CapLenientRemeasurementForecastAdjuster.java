package com.acme.finance.leasing.remeasurement.score;

public record CapLenientRemeasurementForecastAdjuster(double cap) implements LenientRemeasurementForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRemeasurementForecast item, double value) {
        return Math.min(value, cap);
    }
}
