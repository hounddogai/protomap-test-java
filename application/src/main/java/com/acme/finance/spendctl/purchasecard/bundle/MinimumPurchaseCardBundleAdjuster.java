package com.acme.finance.spendctl.purchasecard.bundle;

public record MinimumPurchaseCardBundleAdjuster(double minimum) implements PurchaseCardBundleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
