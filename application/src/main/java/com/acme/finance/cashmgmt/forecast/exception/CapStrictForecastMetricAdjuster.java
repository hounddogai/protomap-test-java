package com.acme.finance.cashmgmt.forecast.exception;

public record CapStrictForecastMetricAdjuster(double cap) implements StrictForecastMetricModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictForecastMetric item, double value) {
        return Math.min(value, cap);
    }
}
