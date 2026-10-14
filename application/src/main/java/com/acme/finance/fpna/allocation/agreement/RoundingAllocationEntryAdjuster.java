package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationEntryAdjuster(double step) implements AllocationEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
