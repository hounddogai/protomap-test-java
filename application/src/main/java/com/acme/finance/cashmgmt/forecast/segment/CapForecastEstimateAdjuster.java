package com.acme.finance.cashmgmt.forecast.segment;

public record CapForecastEstimateAdjuster(double cap) implements ForecastEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastEstimate item, double value) {
        return Math.min(value, cap);
    }
}
