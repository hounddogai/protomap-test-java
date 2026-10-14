package com.acme.finance.investor.allocation.variance;

public record CapAllocationCycleAdjuster(double cap) implements AllocationCycleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationCycle item, double value) {
        return Math.min(value, cap);
    }
}
