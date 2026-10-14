package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedForecastCheckpointAdjuster(double step) implements WeightedForecastCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedForecastCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
