package com.acme.finance.fpna.allocation.agreement;

public record CapAllocationEntryAdjuster(double cap) implements AllocationEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return Math.min(value, cap);
    }
}
