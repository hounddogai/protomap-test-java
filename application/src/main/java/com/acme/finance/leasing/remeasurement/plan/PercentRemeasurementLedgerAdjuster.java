package com.acme.finance.leasing.remeasurement.plan;

public record PercentRemeasurementLedgerAdjuster(double percent) implements RemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
