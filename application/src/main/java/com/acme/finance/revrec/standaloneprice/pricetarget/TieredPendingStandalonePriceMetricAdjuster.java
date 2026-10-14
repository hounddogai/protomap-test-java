package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.List;

public record TieredPendingStandalonePriceMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
