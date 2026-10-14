package com.acme.finance.investor.allocation.adjustment;

public record CapAllocationDigestAdjuster(double cap) implements AllocationDigestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationDigest item, double value) {
        return Math.min(value, cap);
    }
}
