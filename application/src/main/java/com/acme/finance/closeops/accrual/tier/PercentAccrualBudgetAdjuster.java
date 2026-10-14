package com.acme.finance.closeops.accrual.tier;

public record PercentAccrualBudgetAdjuster(double percent) implements AccrualBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
