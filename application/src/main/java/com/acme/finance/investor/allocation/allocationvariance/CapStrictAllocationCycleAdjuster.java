package com.acme.finance.investor.allocation.allocationvariance;

public record CapStrictAllocationCycleAdjuster(double cap) implements StrictAllocationCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAllocationCycle item, double value) {
        return Math.min(value, cap);
    }
}
