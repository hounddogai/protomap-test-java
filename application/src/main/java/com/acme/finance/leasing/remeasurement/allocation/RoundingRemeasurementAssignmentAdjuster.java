package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementAssignmentAdjuster(double step) implements RemeasurementAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
