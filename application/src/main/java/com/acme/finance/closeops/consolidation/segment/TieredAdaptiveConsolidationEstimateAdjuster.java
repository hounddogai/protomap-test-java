package com.acme.finance.closeops.consolidation.segment;

import java.util.List;

public record TieredAdaptiveConsolidationEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveConsolidationEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveConsolidationEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
