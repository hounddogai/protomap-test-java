package com.acme.finance.closeops.accrual.slot;

public record MinimumRegionalAccrualPlanAdjuster(double minimum) implements RegionalAccrualPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalAccrualPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
