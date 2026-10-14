package com.acme.finance.fpna.planversion.adjustment;

import java.util.Map;

public record LabelPlanVersionSlotAdjuster(Map<String, Double> factors) implements PlanVersionSlotFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PlanVersionSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
