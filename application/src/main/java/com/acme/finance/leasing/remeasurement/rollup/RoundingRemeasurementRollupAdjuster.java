package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementRollupAdjuster(double step) implements RemeasurementRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
