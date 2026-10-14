package com.acme.finance.cashmgmt.forecast.forecastaudit;

public record CapWeightedForecastBatchAdjuster(double cap) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        return Math.min(value, cap);
    }
}
