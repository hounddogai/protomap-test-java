package com.acme.finance.fpna.planversion.baseline;

import java.util.Map;

public record LabelPlanVersionGroupAdjuster(Map<String, Double> factors) implements PlanVersionGroupFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PlanVersionGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
