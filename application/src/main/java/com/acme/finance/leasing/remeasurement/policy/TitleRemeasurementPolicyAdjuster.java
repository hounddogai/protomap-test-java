package com.acme.finance.leasing.remeasurement.policy;

import java.util.Map;

public record TitleRemeasurementPolicyAdjuster(Map<String, Double> factors) implements RemeasurementPolicyFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RemeasurementPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
