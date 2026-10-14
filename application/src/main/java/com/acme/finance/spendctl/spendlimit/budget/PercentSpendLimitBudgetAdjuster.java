package com.acme.finance.spendctl.spendlimit.budget;

public record PercentSpendLimitBudgetAdjuster(double percent) implements SpendLimitBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SpendLimitBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
