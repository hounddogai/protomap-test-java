package com.acme.finance.leasing.remeasurement.allocation;

public record PercentRemeasurementAssignmentAdjuster(double percent) implements RemeasurementAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
