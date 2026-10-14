package com.acme.finance.fpna.planversion.allocation;

public record MinimumManualPlanVersionBudgetAdjuster(double minimum) implements ManualPlanVersionBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPlanVersionBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
