package com.acme.finance.leasing.rightofuse.budget;

public record MinimumFallbackRightOfUseSegmentAdjuster(double minimum) implements FallbackRightOfUseSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRightOfUseSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
