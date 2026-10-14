package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementDigestAdjuster(double step) implements RemeasurementDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
