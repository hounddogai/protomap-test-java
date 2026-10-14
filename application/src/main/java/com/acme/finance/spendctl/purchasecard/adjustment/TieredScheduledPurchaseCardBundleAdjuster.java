package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;

public record TieredScheduledPurchaseCardBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledPurchaseCardBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledPurchaseCardBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
