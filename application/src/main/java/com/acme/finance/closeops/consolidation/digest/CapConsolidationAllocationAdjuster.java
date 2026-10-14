package com.acme.finance.closeops.consolidation.digest;

public record CapConsolidationAllocationAdjuster(double cap) implements ConsolidationAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ConsolidationAllocation item, double value) {
        return Math.min(value, cap);
    }
}
