package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitBudgetAdjuster(double step) implements SpendLimitBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
