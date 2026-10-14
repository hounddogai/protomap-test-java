package com.acme.finance.spendctl.purchasecard.preference;

import java.util.List;

public record TieredPurchaseCardPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PurchaseCardPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PurchaseCardPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
