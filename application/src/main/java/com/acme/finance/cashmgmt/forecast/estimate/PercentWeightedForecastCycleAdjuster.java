package com.acme.finance.cashmgmt.forecast.estimate;

public record PercentWeightedForecastCycleAdjuster(double percent) implements WeightedForecastCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedForecastCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
