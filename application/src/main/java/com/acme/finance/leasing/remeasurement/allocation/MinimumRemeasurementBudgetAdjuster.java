package com.acme.finance.leasing.remeasurement.allocation;

public record MinimumRemeasurementBudgetAdjuster(double minimum) implements RemeasurementBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
