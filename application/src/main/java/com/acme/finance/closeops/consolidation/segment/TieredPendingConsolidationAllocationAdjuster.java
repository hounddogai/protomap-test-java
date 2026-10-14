package com.acme.finance.closeops.consolidation.segment;

import java.util.List;

public record TieredPendingConsolidationAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingConsolidationAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
