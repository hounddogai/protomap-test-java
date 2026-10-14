package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;

public record TieredGlobalPurchaseCardMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
