package com.acme.finance.investor.allocation.entry;

public record CapAllocationEntryAdjuster(double cap) implements AllocationEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return Math.min(value, cap);
    }
}
