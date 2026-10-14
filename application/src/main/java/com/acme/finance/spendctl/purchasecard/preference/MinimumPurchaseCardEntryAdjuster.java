package com.acme.finance.spendctl.purchasecard.preference;

public record MinimumPurchaseCardEntryAdjuster(double minimum) implements PurchaseCardEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PurchaseCardEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
