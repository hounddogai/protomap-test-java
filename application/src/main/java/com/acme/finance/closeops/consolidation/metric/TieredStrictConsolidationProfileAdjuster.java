package com.acme.finance.closeops.consolidation.metric;

import java.util.List;

public record TieredStrictConsolidationProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictConsolidationProfileFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictConsolidationProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
