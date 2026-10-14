package com.acme.finance.spendctl.policybreach.breachmetric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPolicyBreachBudgetAdjuster(double step) implements PolicyBreachBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PolicyBreachBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
