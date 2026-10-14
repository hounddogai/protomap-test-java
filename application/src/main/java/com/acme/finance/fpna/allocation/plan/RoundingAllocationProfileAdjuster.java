package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationProfileAdjuster(double step) implements AllocationProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
