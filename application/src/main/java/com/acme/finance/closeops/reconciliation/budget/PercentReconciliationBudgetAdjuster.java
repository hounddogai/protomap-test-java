package com.acme.finance.closeops.reconciliation.budget;

public record PercentReconciliationBudgetAdjuster(double percent) implements ReconciliationBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
