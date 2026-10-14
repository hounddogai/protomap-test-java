package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedSweepForecastAdjuster(double step) implements WeightedSweepForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedSweepForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
