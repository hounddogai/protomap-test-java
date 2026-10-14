package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementRequestAdjuster(double step) implements RemeasurementRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
