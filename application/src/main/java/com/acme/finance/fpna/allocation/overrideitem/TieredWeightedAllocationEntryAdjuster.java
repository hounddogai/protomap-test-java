package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;

public record TieredWeightedAllocationEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedAllocationEntryStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedAllocationEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
