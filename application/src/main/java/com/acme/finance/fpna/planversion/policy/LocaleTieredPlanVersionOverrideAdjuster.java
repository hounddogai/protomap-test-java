package com.acme.finance.fpna.planversion.policy;

import java.util.Map;

public record LocaleTieredPlanVersionOverrideAdjuster(
        Map<String, Double> factors) implements TieredPlanVersionOverrideAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(TieredPlanVersionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
