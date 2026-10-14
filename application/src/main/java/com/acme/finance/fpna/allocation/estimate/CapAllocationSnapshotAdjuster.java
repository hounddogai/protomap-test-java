package com.acme.finance.fpna.allocation.estimate;

public record CapAllocationSnapshotAdjuster(double cap) implements AllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
