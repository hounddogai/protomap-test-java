package com.acme.finance.investor.allocation.claim;

public record PercentCappedAllocationSnapshotAdjuster(double percent) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
