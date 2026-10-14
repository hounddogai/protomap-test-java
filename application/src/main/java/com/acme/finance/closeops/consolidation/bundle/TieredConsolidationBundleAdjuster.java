package com.acme.finance.closeops.consolidation.bundle;

import java.util.List;

public record TieredConsolidationBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationBundleModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
