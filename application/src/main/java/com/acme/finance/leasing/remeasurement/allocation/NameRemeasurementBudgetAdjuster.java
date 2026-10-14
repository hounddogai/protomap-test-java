package com.acme.finance.leasing.remeasurement.allocation;

import java.util.Map;

public record NameRemeasurementBudgetAdjuster(Map<String, Double> factors) implements RemeasurementBudgetAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RemeasurementBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
