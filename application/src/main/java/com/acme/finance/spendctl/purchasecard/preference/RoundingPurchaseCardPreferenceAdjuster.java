package com.acme.finance.spendctl.purchasecard.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPurchaseCardPreferenceAdjuster(double step) implements PurchaseCardPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PurchaseCardPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
