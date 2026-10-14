package com.acme.finance.cashmgmt.forecast.forecastaudit;

public record WeightedForecastBatchStartsAtOffsetAdjuster(double weight) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
