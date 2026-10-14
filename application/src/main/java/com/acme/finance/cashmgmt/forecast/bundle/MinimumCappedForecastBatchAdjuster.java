package com.acme.finance.cashmgmt.forecast.bundle;

public record MinimumCappedForecastBatchAdjuster(double minimum) implements CappedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedForecastBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
