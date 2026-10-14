package com.acme.finance.fpna.allocation.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationRequestAdjuster(double step) implements AllocationRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
