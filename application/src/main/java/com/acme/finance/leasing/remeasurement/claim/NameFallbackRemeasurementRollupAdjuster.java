package com.acme.finance.leasing.remeasurement.claim;

import java.util.Map;

public record NameFallbackRemeasurementRollupAdjuster(
        Map<String, Double> factors) implements FallbackRemeasurementRollupFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackRemeasurementRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
