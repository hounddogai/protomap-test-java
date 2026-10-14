package com.acme.finance.fpna.planversion.slot;

import java.util.Map;

public record NameBatchedPlanVersionSlotAdjuster(
        Map<String, Double> factors) implements BatchedPlanVersionSlotAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedPlanVersionSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
