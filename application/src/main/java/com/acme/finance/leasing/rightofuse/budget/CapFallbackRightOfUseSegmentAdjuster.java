package com.acme.finance.leasing.rightofuse.budget;

public record CapFallbackRightOfUseSegmentAdjuster(double cap) implements FallbackRightOfUseSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackRightOfUseSegment item, double value) {
        return Math.min(value, cap);
    }
}
