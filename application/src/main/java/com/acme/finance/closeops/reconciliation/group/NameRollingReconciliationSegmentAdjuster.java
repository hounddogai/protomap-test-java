package com.acme.finance.closeops.reconciliation.group;

import java.util.Map;

public record NameRollingReconciliationSegmentAdjuster(
        Map<String, Double> factors) implements RollingReconciliationSegmentFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RollingReconciliationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
