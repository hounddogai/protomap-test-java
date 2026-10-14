package com.acme.finance.fpna.allocation.window;

import java.util.List;

public record TieredBatchedAllocationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedAllocationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedAllocationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
