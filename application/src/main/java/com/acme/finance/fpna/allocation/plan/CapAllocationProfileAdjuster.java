package com.acme.finance.fpna.allocation.plan;

public record CapAllocationProfileAdjuster(double cap) implements AllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationProfile item, double value) {
        return Math.min(value, cap);
    }
}
