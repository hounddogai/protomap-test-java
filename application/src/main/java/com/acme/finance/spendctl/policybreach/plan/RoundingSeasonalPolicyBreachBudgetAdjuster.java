package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalPolicyBreachBudgetAdjuster(double step) implements SeasonalPolicyBreachBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalPolicyBreachBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
