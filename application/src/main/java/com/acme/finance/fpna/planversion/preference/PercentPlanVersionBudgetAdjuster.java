package com.acme.finance.fpna.planversion.preference;

public record PercentPlanVersionBudgetAdjuster(double percent) implements PlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
