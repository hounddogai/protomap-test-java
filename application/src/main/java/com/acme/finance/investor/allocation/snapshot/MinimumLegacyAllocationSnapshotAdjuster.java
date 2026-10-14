package com.acme.finance.investor.allocation.snapshot;

public record MinimumLegacyAllocationSnapshotAdjuster(double minimum) implements LegacyAllocationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyAllocationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
