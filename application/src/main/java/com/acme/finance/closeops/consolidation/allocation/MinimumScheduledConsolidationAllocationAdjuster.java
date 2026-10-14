package com.acme.finance.closeops.consolidation.allocation;

public record MinimumScheduledConsolidationAllocationAdjuster(
        double minimum) implements ScheduledConsolidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledConsolidationAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
