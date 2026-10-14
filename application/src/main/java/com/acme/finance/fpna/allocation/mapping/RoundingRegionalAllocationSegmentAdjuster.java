package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAllocationSegmentAdjuster(double step) implements RegionalAllocationSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAllocationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
