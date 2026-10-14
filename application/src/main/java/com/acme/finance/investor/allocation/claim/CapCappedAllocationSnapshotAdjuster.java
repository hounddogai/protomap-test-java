package com.acme.finance.investor.allocation.claim;

public record CapCappedAllocationSnapshotAdjuster(double cap) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
