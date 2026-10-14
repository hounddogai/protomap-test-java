package com.acme.finance.closeops.consolidation.allocation;

public record CapScheduledConsolidationAllocationAdjuster(
        double cap) implements ScheduledConsolidationAllocationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledConsolidationAllocation item, double value) {
        return Math.min(value, cap);
    }
}
