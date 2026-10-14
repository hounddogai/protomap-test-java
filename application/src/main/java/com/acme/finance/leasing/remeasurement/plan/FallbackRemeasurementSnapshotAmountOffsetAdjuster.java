package com.acme.finance.leasing.remeasurement.plan;

public record FallbackRemeasurementSnapshotAmountOffsetAdjuster(
        double weight) implements FallbackRemeasurementSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(FallbackRemeasurementSnapshot item, double value) {
        return value + item.getAmount() * weight;
    }
}
