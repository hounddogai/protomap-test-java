package com.acme.finance.cashmgmt.sweep.allocation;

public record CapSweepAllocationAdjuster(double cap) implements SweepAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepAllocation item, double value) {
        return Math.min(value, cap);
    }
}
