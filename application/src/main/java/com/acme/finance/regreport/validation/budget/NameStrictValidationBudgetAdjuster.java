package com.acme.finance.regreport.validation.budget;

import java.util.Map;

public record NameStrictValidationBudgetAdjuster(
        Map<String, Double> factors) implements StrictValidationBudgetAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictValidationBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
