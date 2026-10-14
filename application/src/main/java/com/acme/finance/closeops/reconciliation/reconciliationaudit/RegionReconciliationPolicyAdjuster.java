package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.Map;

public record RegionReconciliationPolicyAdjuster(Map<String, Double> factors) implements ReconciliationPolicyFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ReconciliationPolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
