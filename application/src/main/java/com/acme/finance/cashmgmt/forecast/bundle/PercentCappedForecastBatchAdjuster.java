package com.acme.finance.cashmgmt.forecast.bundle;

public record PercentCappedForecastBatchAdjuster(double percent) implements CappedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedForecastBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
