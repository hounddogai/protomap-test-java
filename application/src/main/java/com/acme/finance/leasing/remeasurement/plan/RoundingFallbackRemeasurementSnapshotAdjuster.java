package com.acme.finance.leasing.remeasurement.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackRemeasurementSnapshotAdjuster(
        double step) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
