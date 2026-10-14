package com.acme.finance.fpna.allocation.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationSummaryAdjuster(double step) implements AllocationSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
