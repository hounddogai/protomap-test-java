package com.acme.finance.leasing.remeasurement.metric;

public record CapRemeasurementRequestAdjuster(double cap) implements RemeasurementRequestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementRequest item, double value) {
        return Math.min(value, cap);
    }
}
