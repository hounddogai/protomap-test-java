package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackRightOfUseSegmentAdjuster(double step) implements FallbackRightOfUseSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackRightOfUseSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
