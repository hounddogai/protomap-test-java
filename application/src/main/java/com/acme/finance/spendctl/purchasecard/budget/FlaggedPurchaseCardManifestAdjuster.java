package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPurchaseCardManifestAdjuster(
        Registry flags,
        String flag,
        double percent) implements PurchaseCardManifestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PurchaseCardManifest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
