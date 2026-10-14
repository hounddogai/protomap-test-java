package com.acme.finance.closeops.reconciliation.budget;

import java.util.Map;

public record TitleReconciliationBudgetAdjuster(Map<String, Double> factors) implements ReconciliationBudgetFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ReconciliationBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
