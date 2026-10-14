package com.acme.finance.closeops.consolidation.segment;

import java.util.Map;

public record LabelPendingConsolidationAllocationAdjuster(
        Map<String, Double> factors) implements PendingConsolidationAllocationStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PendingConsolidationAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
