package com.acme.finance.fpna.allocation.overrideitem;

public record CapWeightedAllocationEntryAdjuster(double cap) implements WeightedAllocationEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedAllocationEntry item, double value) {
        return Math.min(value, cap);
    }
}
