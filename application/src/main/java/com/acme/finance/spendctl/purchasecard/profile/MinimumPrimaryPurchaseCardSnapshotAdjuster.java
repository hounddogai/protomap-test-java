package com.acme.finance.spendctl.purchasecard.profile;

public record MinimumPrimaryPurchaseCardSnapshotAdjuster(double minimum) implements PrimaryPurchaseCardSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
