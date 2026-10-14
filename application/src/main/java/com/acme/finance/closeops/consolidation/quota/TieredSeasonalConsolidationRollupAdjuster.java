package com.acme.finance.closeops.consolidation.quota;

import java.util.List;

public record TieredSeasonalConsolidationRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalConsolidationRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
