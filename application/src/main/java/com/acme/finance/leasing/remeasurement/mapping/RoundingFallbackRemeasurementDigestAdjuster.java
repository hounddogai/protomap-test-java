package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackRemeasurementDigestAdjuster(double step) implements FallbackRemeasurementDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackRemeasurementDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
