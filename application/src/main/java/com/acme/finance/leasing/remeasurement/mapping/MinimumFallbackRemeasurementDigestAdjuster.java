package com.acme.finance.leasing.remeasurement.mapping;

public record MinimumFallbackRemeasurementDigestAdjuster(
        double minimum) implements FallbackRemeasurementDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRemeasurementDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
