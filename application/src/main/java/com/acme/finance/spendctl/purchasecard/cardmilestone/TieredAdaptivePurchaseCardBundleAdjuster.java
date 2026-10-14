package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.List;

public record TieredAdaptivePurchaseCardBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptivePurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptivePurchaseCardBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
