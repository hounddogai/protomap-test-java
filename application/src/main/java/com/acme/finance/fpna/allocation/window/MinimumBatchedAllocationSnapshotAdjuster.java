package com.acme.finance.fpna.allocation.window;

public record MinimumBatchedAllocationSnapshotAdjuster(double minimum) implements BatchedAllocationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedAllocationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
