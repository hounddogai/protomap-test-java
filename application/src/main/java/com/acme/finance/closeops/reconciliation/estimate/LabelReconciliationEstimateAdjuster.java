package com.acme.finance.closeops.reconciliation.estimate;

import java.util.Map;

public record LabelReconciliationEstimateAdjuster(Map<String, Double> factors) implements ReconciliationEstimateStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ReconciliationEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
