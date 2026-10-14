package com.acme.finance.leasing.remeasurement.plan;

import java.util.Map;

public record CountryFallbackRemeasurementSnapshotAdjuster(
        Map<String, Double> factors) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
