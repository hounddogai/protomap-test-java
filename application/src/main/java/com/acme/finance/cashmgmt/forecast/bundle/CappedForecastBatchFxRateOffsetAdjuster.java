package com.acme.finance.cashmgmt.forecast.bundle;

public record CappedForecastBatchFxRateOffsetAdjuster(double weight) implements CappedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(CappedForecastBatch item, double value) {
        return value + item.getFxRate() * weight;
    }
}
