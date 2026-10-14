package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;

public record TieredStrictConsolidationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictConsolidationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictConsolidationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
