package com.acme.finance.spendctl.policybreach.baseline;

import java.util.Map;

public record UnitFallbackPolicyBreachRecordAdjuster(
        Map<String, Double> factors) implements FallbackPolicyBreachRecordAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackPolicyBreachRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
