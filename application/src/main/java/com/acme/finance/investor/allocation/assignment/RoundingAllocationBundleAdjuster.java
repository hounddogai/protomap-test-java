package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationBundleAdjuster(double step) implements AllocationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
