package com.acme.finance.closeops.accrual.slot;

import java.util.Map;

public record TitleRegionalAccrualPlanAdjuster(Map<String, Double> factors) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
