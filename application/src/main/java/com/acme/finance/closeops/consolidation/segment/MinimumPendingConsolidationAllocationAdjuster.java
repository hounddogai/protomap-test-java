package com.acme.finance.closeops.consolidation.segment;

public record MinimumPendingConsolidationAllocationAdjuster(
        double minimum) implements PendingConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingConsolidationAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
