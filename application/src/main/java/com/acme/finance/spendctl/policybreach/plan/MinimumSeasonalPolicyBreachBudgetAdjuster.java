package com.acme.finance.spendctl.policybreach.plan;

public record MinimumSeasonalPolicyBreachBudgetAdjuster(double minimum) implements SeasonalPolicyBreachBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPolicyBreachBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
