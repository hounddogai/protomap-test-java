package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationSegmentAdjuster(double step) implements AllocationSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
