package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.Map;

public record LabelAdaptiveStandalonePriceBundleAdjuster(
        Map<String, Double> factors) implements AdaptiveStandalonePriceBundleAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveStandalonePriceBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
