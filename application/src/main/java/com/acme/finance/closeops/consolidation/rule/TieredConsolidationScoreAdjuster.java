package com.acme.finance.closeops.consolidation.rule;

import java.util.List;

public record TieredConsolidationScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationScoreModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
