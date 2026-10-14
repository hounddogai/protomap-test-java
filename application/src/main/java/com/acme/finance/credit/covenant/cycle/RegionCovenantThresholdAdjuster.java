package com.acme.finance.credit.covenant.cycle;

import java.util.Map;

public record RegionCovenantThresholdAdjuster(Map<String, Double> factors) implements CovenantThresholdFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CovenantThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
