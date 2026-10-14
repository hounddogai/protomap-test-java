package com.acme.finance.credit.exposure.budget;

import java.util.Map;

public record TitlePendingExposureBudgetAdjuster(Map<String, Double> factors) implements PendingExposureBudgetStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PendingExposureBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
