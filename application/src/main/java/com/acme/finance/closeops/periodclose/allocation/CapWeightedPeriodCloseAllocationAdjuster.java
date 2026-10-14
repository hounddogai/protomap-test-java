package com.acme.finance.closeops.periodclose.allocation;

public record CapWeightedPeriodCloseAllocationAdjuster(double cap) implements WeightedPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedPeriodCloseAllocation item, double value) {
        return Math.min(value, cap);
    }
}
