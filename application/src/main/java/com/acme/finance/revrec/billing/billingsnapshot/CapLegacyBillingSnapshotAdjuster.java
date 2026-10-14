package com.acme.finance.revrec.billing.billingsnapshot;

public record CapLegacyBillingSnapshotAdjuster(double cap) implements LegacyBillingSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyBillingSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
