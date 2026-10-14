package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

public record TieredFallbackConsolidationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackConsolidationTargetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackConsolidationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
