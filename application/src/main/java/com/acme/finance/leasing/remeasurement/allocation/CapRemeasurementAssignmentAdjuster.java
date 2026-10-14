package com.acme.finance.leasing.remeasurement.allocation;

public record CapRemeasurementAssignmentAdjuster(double cap) implements RemeasurementAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementAssignment item, double value) {
        return Math.min(value, cap);
    }
}
