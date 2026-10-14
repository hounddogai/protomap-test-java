package com.acme.finance.leasing.remeasurement.allocation;

public record MinimumRemeasurementPlanAdjuster(double minimum) implements RemeasurementPlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
