package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.Map;

public record UnitPendingStandalonePriceMetricAdjuster(
        Map<String, Double> factors) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
