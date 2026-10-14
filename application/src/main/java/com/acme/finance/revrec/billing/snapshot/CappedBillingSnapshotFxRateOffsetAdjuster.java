package com.acme.finance.revrec.billing.snapshot;

public record CappedBillingSnapshotFxRateOffsetAdjuster(double weight) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        return value + item.getFxRate() * weight;
    }
}
