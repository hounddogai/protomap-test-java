package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedForecastBatchAdjuster(double step) implements WeightedForecastBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedForecastBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
