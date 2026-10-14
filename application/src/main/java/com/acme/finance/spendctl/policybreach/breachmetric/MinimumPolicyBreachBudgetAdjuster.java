package com.acme.finance.spendctl.policybreach.breachmetric;

public record MinimumPolicyBreachBudgetAdjuster(double minimum) implements PolicyBreachBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PolicyBreachBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
