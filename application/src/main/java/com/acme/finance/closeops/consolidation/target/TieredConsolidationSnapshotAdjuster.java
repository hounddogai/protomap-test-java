package com.acme.finance.closeops.consolidation.target;

import java.util.List;

public record TieredConsolidationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
