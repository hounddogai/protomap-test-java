package com.acme.finance.fpna.allocation.plan;

public record CapAllocationPolicyAdjuster(double cap) implements AllocationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
