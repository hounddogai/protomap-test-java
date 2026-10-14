package com.acme.finance.spendctl.policybreach.plan;

public record PercentSeasonalPolicyBreachBudgetAdjuster(double percent) implements SeasonalPolicyBreachBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalPolicyBreachBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
