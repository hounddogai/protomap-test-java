package com.acme.finance.revrec.billing.snapshot;

public record CapCappedBillingSnapshotAdjuster(double cap) implements CappedBillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedBillingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
