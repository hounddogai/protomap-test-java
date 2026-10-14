package com.acme.finance.investor.allocation.window;

public record CapAllocationTargetAdjuster(double cap) implements AllocationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationTarget item, double value) {
        return Math.min(value, cap);
    }
}
