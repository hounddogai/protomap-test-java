package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

public record TieredWeightedForecastBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
