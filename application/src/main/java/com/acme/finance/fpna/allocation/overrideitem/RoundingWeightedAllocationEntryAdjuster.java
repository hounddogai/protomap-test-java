package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedAllocationEntryAdjuster(double step) implements WeightedAllocationEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedAllocationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
