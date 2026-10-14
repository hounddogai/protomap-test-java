package com.acme.finance.leasing.remeasurement.policy;

public record MinimumRemeasurementSummaryAdjuster(double minimum) implements RemeasurementSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
