package com.acme.finance.fpna.planversion.slot;

import java.util.Map;

public record LabelScheduledPlanVersionRollupAdjuster(
        Map<String, Double> factors) implements ScheduledPlanVersionRollupAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledPlanVersionRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
