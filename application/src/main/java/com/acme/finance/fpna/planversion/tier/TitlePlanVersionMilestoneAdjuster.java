package com.acme.finance.fpna.planversion.tier;

import java.util.Map;

public record TitlePlanVersionMilestoneAdjuster(Map<String, Double> factors) implements PlanVersionMilestoneModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PlanVersionMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
