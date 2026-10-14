package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;

public record TieredDefaultPurchaseCardPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultPurchaseCardPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultPurchaseCardPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
