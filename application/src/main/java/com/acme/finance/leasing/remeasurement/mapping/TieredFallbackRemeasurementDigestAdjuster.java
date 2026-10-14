package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

public record TieredFallbackRemeasurementDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackRemeasurementDigestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackRemeasurementDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
