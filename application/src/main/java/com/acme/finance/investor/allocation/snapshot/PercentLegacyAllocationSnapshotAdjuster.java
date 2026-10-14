package com.acme.finance.investor.allocation.snapshot;

public record PercentLegacyAllocationSnapshotAdjuster(double percent) implements LegacyAllocationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAllocationSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
