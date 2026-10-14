package com.acme.finance.leasing.remeasurement.metric;

public record MinimumRemeasurementMetricAdjuster(double minimum) implements RemeasurementMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
