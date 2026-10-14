package com.acme.finance.fpna.allocation.slot;

import java.util.Map;

public record CategoryAllocationSlotAdjuster(Map<String, Double> factors) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
