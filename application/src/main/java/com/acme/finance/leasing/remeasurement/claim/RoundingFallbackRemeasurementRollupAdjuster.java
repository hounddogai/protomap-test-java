package com.acme.finance.leasing.remeasurement.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackRemeasurementRollupAdjuster(double step) implements FallbackRemeasurementRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackRemeasurementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
