package com.acme.finance.revrec.billing.digest;

public record PercentBillingSnapshotAdjuster(double percent) implements BillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
