package com.acme.finance.investor.allocation.claim;

public record MinimumCappedAllocationSnapshotAdjuster(double minimum) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
