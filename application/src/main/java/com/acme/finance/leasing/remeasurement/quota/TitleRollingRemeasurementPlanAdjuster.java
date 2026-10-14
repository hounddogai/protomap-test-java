package com.acme.finance.leasing.remeasurement.quota;

import java.util.Map;

public record TitleRollingRemeasurementPlanAdjuster(
        Map<String, Double> factors) implements RollingRemeasurementPlanModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingRemeasurementPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
