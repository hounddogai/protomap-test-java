package com.acme.finance.cashmgmt.sweep.allocation;

public record PercentSweepAllocationAdjuster(double percent) implements SweepAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SweepAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
