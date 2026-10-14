package com.acme.finance.closeops.reconciliation.rollup;

import java.util.Map;

public record SourceReconciliationRollupAdjuster(Map<String, Double> factors) implements ReconciliationRollupStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ReconciliationRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
