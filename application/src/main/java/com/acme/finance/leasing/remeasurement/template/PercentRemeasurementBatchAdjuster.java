package com.acme.finance.leasing.remeasurement.template;

public record PercentRemeasurementBatchAdjuster(double percent) implements RemeasurementBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
