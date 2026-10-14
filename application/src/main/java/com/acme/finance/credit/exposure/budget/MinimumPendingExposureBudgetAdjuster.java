package com.acme.finance.credit.exposure.budget;

public record MinimumPendingExposureBudgetAdjuster(double minimum) implements PendingExposureBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingExposureBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
