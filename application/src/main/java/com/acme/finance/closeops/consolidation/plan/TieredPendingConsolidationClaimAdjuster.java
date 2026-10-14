package com.acme.finance.closeops.consolidation.plan;

import java.util.List;

public record TieredPendingConsolidationClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingConsolidationClaimFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingConsolidationClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
