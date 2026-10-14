package com.acme.finance.fpna.allocation.estimate;

public record MinimumAllocationSnapshotAdjuster(double minimum) implements AllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
