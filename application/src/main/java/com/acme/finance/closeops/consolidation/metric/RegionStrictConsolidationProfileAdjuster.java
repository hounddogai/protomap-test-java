package com.acme.finance.closeops.consolidation.metric;

import java.util.Map;

public record RegionStrictConsolidationProfileAdjuster(
        Map<String, Double> factors) implements StrictConsolidationProfileFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StrictConsolidationProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
