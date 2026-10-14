package com.acme.finance.fpna.planversion.profile;

public record MinimumPendingPlanVersionBudgetAdjuster(double minimum) implements PendingPlanVersionBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingPlanVersionBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
