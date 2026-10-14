package com.acme.finance.cashmgmt.cashposition.metric;

public record CashPositionSnapshotBatchSizeOffsetAdjuster(double weight) implements CashPositionSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(CashPositionSnapshot item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
