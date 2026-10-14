package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPrimaryPurchaseCardSnapshotAdjuster(
        Registry flags,
        String flag,
        double percent) implements PrimaryPurchaseCardSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSnapshot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
