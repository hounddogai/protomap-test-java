package com.acme.finance.cashmgmt.sweep.forecast;

public record CapSweepForecastAdjuster(double cap) implements SweepForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepForecast item, double value) {
        return Math.min(value, cap);
    }
}
