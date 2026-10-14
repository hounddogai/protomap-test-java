package com.acme.finance.investor.allocation.cycle;

public record CapScheduledAllocationCycleAdjuster(double cap) implements ScheduledAllocationCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledAllocationCycle item, double value) {
        return Math.min(value, cap);
    }
}
