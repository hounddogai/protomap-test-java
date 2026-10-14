package com.acme.finance.revrec.billing.snapshot;

public record PercentCappedBillingSnapshotAdjuster(double percent) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
