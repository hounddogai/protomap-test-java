package com.acme.finance.leasing.remeasurement.policy;

public record CapRemeasurementSummaryAdjuster(double cap) implements RemeasurementSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementSummary item, double value) {
        return Math.min(value, cap);
    }
}
