package com.acme.finance.leasing.remeasurement.template;

public record CapRemeasurementBatchAdjuster(double cap) implements RemeasurementBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementBatch item, double value) {
        return Math.min(value, cap);
    }
}
