package com.acme.finance.cashmgmt.forecast.estimate;

public record CapWeightedForecastCycleAdjuster(double cap) implements WeightedForecastCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedForecastCycle item, double value) {
        return Math.min(value, cap);
    }
}
