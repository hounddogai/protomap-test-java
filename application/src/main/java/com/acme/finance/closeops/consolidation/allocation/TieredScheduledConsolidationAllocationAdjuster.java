package com.acme.finance.closeops.consolidation.allocation;

import java.util.List;

public record TieredScheduledConsolidationAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledConsolidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledConsolidationAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
