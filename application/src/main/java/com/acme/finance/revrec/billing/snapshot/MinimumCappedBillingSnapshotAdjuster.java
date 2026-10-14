package com.acme.finance.revrec.billing.snapshot;

public record MinimumCappedBillingSnapshotAdjuster(double minimum) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
