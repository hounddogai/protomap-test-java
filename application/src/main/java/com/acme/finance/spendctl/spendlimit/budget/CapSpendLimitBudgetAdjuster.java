package com.acme.finance.spendctl.spendlimit.budget;

public record CapSpendLimitBudgetAdjuster(double cap) implements SpendLimitBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitBudget item, double value) {
        return Math.min(value, cap);
    }
}
