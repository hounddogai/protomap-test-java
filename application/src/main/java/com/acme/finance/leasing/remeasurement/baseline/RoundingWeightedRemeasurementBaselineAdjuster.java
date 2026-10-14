package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedRemeasurementBaselineAdjuster(
        double step) implements WeightedRemeasurementBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedRemeasurementBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
