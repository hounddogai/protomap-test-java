package com.acme.finance.spendctl.purchasecard.cardtier;

public record PercentPurchaseCardDigestAdjuster(double percent) implements PurchaseCardDigestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
