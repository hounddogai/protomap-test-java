package com.acme.finance.fpna.planversion.rollup;

import java.util.Map;

public record LabelPlanVersionAssignmentAdjuster(Map<String, Double> factors) implements PlanVersionAssignmentModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(PlanVersionAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
