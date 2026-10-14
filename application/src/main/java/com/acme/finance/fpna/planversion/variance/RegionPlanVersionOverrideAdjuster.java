package com.acme.finance.fpna.planversion.variance;

import java.util.Map;

public record RegionPlanVersionOverrideAdjuster(Map<String, Double> factors) implements PlanVersionOverrideModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PlanVersionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
