package com.acme.finance.fpna.allocation.bundle;

public record CapBatchedAllocationEntryAdjuster(double cap) implements BatchedAllocationEntryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedAllocationEntry item, double value) {
        return Math.min(value, cap);
    }
}
