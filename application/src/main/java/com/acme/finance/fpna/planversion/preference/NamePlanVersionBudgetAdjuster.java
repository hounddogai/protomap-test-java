package com.acme.finance.fpna.planversion.preference;

import java.util.Map;

public record NamePlanVersionBudgetAdjuster(Map<String, Double> factors) implements PlanVersionBudgetFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PlanVersionBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
