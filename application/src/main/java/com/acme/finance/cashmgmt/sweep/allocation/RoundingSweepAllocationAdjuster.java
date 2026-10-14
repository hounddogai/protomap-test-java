package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepAllocationAdjuster(double step) implements SweepAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
