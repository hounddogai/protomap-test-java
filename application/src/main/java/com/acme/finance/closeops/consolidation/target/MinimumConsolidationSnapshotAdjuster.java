package com.acme.finance.closeops.consolidation.target;

public record MinimumConsolidationSnapshotAdjuster(double minimum) implements ConsolidationSnapshotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationSnapshot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
