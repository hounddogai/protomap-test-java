package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementMetricAdjuster(double step) implements RemeasurementMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
