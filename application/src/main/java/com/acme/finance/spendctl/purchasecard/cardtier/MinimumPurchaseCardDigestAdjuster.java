package com.acme.finance.spendctl.purchasecard.cardtier;

public record MinimumPurchaseCardDigestAdjuster(double minimum) implements PurchaseCardDigestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
