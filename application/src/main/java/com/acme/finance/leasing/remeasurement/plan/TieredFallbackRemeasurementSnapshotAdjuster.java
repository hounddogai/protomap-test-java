package com.acme.finance.leasing.remeasurement.plan;

import java.util.List;

public record TieredFallbackRemeasurementSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
