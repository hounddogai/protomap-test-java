package com.acme.finance.spendctl.purchasecard.claim;

public record MinimumDefaultPurchaseCardPreferenceAdjuster(
        double minimum) implements DefaultPurchaseCardPreferenceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultPurchaseCardPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
