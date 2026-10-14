package com.acme.finance.investor.allocation.snapshot;

public record CapLegacyAllocationSnapshotAdjuster(double cap) implements LegacyAllocationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAllocationSnapshot item, double value) {
        return Math.min(value, cap);
    }
}
