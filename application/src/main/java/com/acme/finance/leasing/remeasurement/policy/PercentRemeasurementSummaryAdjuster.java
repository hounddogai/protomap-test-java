package com.acme.finance.leasing.remeasurement.policy;

public record PercentRemeasurementSummaryAdjuster(double percent) implements RemeasurementSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
