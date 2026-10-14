package com.acme.finance.cashmgmt.forecast.segment;

public record MinimumForecastEstimateAdjuster(double minimum) implements ForecastEstimateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
