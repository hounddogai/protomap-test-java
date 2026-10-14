package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.Map;

public record TitlePerformanceObligationSnapshotAdjuster(
        Map<String, Double> factors) implements PerformanceObligationSnapshotFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PerformanceObligationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
