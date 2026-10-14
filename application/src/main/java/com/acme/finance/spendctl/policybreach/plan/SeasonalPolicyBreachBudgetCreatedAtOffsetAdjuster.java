package com.acme.finance.spendctl.policybreach.plan;

public record SeasonalPolicyBreachBudgetCreatedAtOffsetAdjuster(
        double weight) implements SeasonalPolicyBreachBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(SeasonalPolicyBreachBudget item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
