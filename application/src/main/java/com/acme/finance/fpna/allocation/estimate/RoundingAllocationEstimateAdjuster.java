package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationEstimateAdjuster(double step) implements AllocationEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
