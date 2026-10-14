package com.acme.finance.spendctl.purchasecard.preference;

public record CapPurchaseCardPreferenceAdjuster(double cap) implements PurchaseCardPreferenceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardPreference item, double value) {
        return Math.min(value, cap);
    }
}
