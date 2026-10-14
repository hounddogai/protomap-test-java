package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationEntryAdjuster(double step) implements AllocationEntryAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
