package com.acme.finance.leasing.rightofuse.segment;

public record MinimumRightOfUseSegmentAdjuster(double minimum) implements RightOfUseSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
