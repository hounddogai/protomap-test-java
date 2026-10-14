package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationBaselineAdjuster(double step) implements AllocationBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
