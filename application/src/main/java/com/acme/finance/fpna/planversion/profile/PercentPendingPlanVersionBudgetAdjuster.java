package com.acme.finance.fpna.planversion.profile;

public record PercentPendingPlanVersionBudgetAdjuster(double percent) implements PendingPlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingPlanVersionBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
