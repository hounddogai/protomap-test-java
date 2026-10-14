package com.acme.finance.fpna.allocation.window;

import java.util.Map;

public record TitleAllocationAuditAdjuster(Map<String, Double> factors) implements AllocationAuditStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AllocationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
