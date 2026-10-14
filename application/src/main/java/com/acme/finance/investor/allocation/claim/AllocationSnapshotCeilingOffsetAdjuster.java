package com.acme.finance.investor.allocation.claim;

public record AllocationSnapshotCeilingOffsetAdjuster(double weight) implements AllocationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AllocationSnapshot item, double value) {
        return value + item.getCeiling() * weight;
    }
}
