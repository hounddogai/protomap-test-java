package com.acme.finance.cashmgmt.forecast.plan;

public record CapWeightedForecastCheckpointAdjuster(double cap) implements WeightedForecastCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedForecastCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
