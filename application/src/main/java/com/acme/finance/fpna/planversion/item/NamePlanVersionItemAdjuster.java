package com.acme.finance.fpna.planversion.item;

import java.util.Map;

public record NamePlanVersionItemAdjuster(Map<String, Double> factors) implements PlanVersionItemStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PlanVersionItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
