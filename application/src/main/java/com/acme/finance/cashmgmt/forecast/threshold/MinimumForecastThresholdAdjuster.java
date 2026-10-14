package com.acme.finance.cashmgmt.forecast.threshold;

public record MinimumForecastThresholdAdjuster(double minimum) implements ForecastThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
