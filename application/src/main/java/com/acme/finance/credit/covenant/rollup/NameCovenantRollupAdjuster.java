package com.acme.finance.credit.covenant.rollup;

import java.util.Map;

public record NameCovenantRollupAdjuster(Map<String, Double> factors) implements CovenantRollupStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(CovenantRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
