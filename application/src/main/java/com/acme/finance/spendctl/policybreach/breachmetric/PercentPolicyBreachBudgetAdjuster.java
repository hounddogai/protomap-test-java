package com.acme.finance.spendctl.policybreach.breachmetric;

public record PercentPolicyBreachBudgetAdjuster(double percent) implements PolicyBreachBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
