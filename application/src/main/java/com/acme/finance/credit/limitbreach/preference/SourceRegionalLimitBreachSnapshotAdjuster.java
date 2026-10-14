package com.acme.finance.credit.limitbreach.preference;

import java.util.Map;

public record SourceRegionalLimitBreachSnapshotAdjuster(
        Map<String, Double> factors) implements RegionalLimitBreachSnapshotFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RegionalLimitBreachSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
