package com.acme.finance.cashmgmt.forecast.threshold;

public record PercentForecastThresholdAdjuster(double percent) implements ForecastThresholdStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
