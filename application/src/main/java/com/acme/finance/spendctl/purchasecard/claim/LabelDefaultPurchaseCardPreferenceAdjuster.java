package com.acme.finance.spendctl.purchasecard.claim;

import java.util.Map;

public record LabelDefaultPurchaseCardPreferenceAdjuster(
        Map<String, Double> factors) implements DefaultPurchaseCardPreferenceFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultPurchaseCardPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
