package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseSegmentAdjuster(double step) implements RightOfUseSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
