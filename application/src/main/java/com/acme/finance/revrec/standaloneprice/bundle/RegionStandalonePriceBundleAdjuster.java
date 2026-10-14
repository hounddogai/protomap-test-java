package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.Map;

public record RegionStandalonePriceBundleAdjuster(
        Map<String, Double> factors) implements StandalonePriceBundleModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StandalonePriceBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
