package com.acme.finance.fpna.allocation.allocationoverride;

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
