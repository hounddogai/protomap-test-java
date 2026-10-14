package com.acme.finance.leasing.remeasurement.template;

public record WeightedRemeasurementLedgerRevisionOffsetAdjuster(
        double weight) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
