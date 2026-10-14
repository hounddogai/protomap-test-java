package com.acme.finance.leasing.remeasurement.metric;

public record PercentRemeasurementRequestAdjuster(double percent) implements RemeasurementRequestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
