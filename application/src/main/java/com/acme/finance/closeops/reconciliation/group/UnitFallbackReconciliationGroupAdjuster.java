package com.acme.finance.closeops.reconciliation.group;

import java.util.Map;

public record UnitFallbackReconciliationGroupAdjuster(
        Map<String, Double> factors) implements FallbackReconciliationGroupStep {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(FallbackReconciliationGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
