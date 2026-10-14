package com.acme.finance.fpna.allocation.estimate;

import java.util.List;

public record TieredAllocationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
