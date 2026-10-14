package com.acme.finance.leasing.remeasurement.template;

public record PercentWeightedRemeasurementLedgerAdjuster(
        double percent) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
