package com.acme.finance.fpna.planversion.baseline;

import java.util.Map;

public record LabelPlanVersionBaselineAdjuster(Map<String, Double> factors) implements PlanVersionBaselineStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PlanVersionBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
