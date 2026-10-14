package com.acme.finance.fpna.allocation.profile;

public record CapAllocationRollupAdjuster(double cap) implements AllocationRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationRollup item, double value) {
        return Math.min(value, cap);
    }
}
