package com.acme.finance.spendctl.purchasecard.profile;

public record CapPrimaryPurchaseCardSnapshotAdjuster(double cap) implements PrimaryPurchaseCardSnapshotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
