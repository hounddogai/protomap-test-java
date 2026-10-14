package com.acme.finance.investor.allocation.claim;

public record CapAllocationClaimAdjuster(double cap) implements AllocationClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationClaim item, double value) {
        return Math.min(value, cap);
    }
}
