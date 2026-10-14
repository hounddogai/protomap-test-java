package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.Map;

public record SegmentBatchedReconciliationCycleAdjuster(
        Map<String, Double> factors) implements BatchedReconciliationCycleAdjuster {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(BatchedReconciliationCycle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
