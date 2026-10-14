package com.acme.finance.spendctl.policybreach.plan;

public record CapSeasonalPolicyBreachBudgetAdjuster(double cap) implements SeasonalPolicyBreachBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalPolicyBreachBudget item, double value) {
        return Math.min(value, cap);
    }
}
