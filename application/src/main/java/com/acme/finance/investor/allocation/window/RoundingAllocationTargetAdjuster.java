package com.acme.finance.investor.allocation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationTargetAdjuster(double step) implements AllocationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
