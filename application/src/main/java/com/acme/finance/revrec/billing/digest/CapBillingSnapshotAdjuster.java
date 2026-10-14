package com.acme.finance.revrec.billing.digest;

public record CapBillingSnapshotAdjuster(double cap) implements BillingSnapshotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
