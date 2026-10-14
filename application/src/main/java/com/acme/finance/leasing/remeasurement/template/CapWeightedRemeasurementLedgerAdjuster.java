package com.acme.finance.leasing.remeasurement.template;

public record CapWeightedRemeasurementLedgerAdjuster(double cap) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        return Math.min(value, cap);
    }
}
