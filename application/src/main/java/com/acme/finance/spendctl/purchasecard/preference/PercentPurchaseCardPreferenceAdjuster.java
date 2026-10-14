package com.acme.finance.spendctl.purchasecard.preference;

public record PercentPurchaseCardPreferenceAdjuster(double percent) implements PurchaseCardPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
