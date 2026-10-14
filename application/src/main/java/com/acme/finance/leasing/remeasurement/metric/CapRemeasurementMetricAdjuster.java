package com.acme.finance.leasing.remeasurement.metric;

public record CapRemeasurementMetricAdjuster(double cap) implements RemeasurementMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RemeasurementMetric item, double value) {
        return Math.min(value, cap);
    }
}
