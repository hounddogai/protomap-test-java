package com.acme.finance.investor.allocation.claim;

public record CapAllocationRollupAdjuster(double cap) implements AllocationRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        return Math.min(value, cap);
    }
}
