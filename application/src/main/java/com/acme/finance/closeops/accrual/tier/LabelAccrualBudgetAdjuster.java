package com.acme.finance.closeops.accrual.tier;

import java.util.Map;

public record LabelAccrualBudgetAdjuster(Map<String, Double> factors) implements AccrualBudgetFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AccrualBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
