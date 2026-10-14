package com.acme.finance.leasing.remeasurement.mapping;

public record PercentFallbackRemeasurementDigestAdjuster(
        double percent) implements FallbackRemeasurementDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackRemeasurementDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
