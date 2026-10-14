package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.Map;

public record SourceBatchedReconciliationPlanAdjuster(
        Map<String, Double> factors) implements BatchedReconciliationPlanAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(BatchedReconciliationPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
