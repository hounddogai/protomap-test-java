package com.acme.finance.leasing.remeasurement.allocation;

public record MinimumRemeasurementAssignmentAdjuster(double minimum) implements RemeasurementAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
