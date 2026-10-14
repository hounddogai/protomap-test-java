package com.acme.finance.cashmgmt.forecast.plan;

public record PercentWeightedForecastCheckpointAdjuster(double percent) implements WeightedForecastCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedForecastCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
