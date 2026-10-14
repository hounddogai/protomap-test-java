package com.acme.finance.spendctl.purchasecard.policy;

import java.util.Map;

public record CountryGlobalPurchaseCardMetricAdjuster(
        Map<String, Double> factors) implements GlobalPurchaseCardMetricFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(GlobalPurchaseCardMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
