package com.acme.finance.spendctl.purchasecard.cardtier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPurchaseCardDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements PurchaseCardDigestModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PurchaseCardDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
