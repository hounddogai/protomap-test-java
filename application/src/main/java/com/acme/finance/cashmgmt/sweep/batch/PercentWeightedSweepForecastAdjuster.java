package com.acme.finance.cashmgmt.sweep.batch;

public record PercentWeightedSweepForecastAdjuster(double percent) implements WeightedSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedSweepForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
