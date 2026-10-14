package com.acme.finance.fpna.allocation.window;

import java.util.Map;

public record TitleBatchedAllocationSnapshotAdjuster(
        Map<String, Double> factors) implements BatchedAllocationSnapshotFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(BatchedAllocationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
