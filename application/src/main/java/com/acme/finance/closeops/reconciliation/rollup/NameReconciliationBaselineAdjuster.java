package com.acme.finance.closeops.reconciliation.rollup;

import java.util.Map;

public record NameReconciliationBaselineAdjuster(
        Map<String, Double> factors) implements ReconciliationBaselineAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ReconciliationBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
