package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.Map;

public record UnitScheduledPurchaseCardBundleAdjuster(
        Map<String, Double> factors) implements ScheduledPurchaseCardBundleFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(ScheduledPurchaseCardBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
