package com.acme.finance.fpna.allocation.estimate;

public record PercentAllocationSnapshotAdjuster(double percent) implements AllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
