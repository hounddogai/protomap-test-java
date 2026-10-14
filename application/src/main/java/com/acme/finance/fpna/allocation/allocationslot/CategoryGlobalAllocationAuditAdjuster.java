package com.acme.finance.fpna.allocation.allocationslot;

import java.util.Map;

public record CategoryGlobalAllocationAuditAdjuster(
        Map<String, Double> factors) implements GlobalAllocationAuditAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(GlobalAllocationAudit item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
