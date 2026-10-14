package com.acme.finance.investor.allocation.allocationassignment;

import java.util.List;

public record TieredGlobalAllocationEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalAllocationEntryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalAllocationEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
