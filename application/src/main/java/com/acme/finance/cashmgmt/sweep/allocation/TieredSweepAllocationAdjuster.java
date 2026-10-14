package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.List;

public record TieredSweepAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SweepAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SweepAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
