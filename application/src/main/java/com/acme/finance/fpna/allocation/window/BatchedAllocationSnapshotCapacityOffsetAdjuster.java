package com.acme.finance.fpna.allocation.window;

public record BatchedAllocationSnapshotCapacityOffsetAdjuster(
        double weight) implements BatchedAllocationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(BatchedAllocationSnapshot item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
