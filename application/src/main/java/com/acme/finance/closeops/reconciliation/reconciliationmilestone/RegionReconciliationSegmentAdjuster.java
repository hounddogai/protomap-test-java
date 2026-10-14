package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.Map;

public record RegionReconciliationSegmentAdjuster(Map<String, Double> factors) implements ReconciliationSegmentStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ReconciliationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
