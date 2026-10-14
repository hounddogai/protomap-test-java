package com.acme.finance.fpna.planversion.bundle;

import java.util.Map;

public record CategoryPlanVersionVarianceAdjuster(Map<String, Double> factors) implements PlanVersionVarianceAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(PlanVersionVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
