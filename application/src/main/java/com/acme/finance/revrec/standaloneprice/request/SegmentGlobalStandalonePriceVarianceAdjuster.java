package com.acme.finance.revrec.standaloneprice.request;

import java.util.Map;

public record SegmentGlobalStandalonePriceVarianceAdjuster(
        Map<String, Double> factors) implements GlobalStandalonePriceVarianceModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(GlobalStandalonePriceVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
