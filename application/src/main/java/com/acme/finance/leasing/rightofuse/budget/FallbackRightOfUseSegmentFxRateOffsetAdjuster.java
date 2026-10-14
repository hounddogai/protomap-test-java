package com.acme.finance.leasing.rightofuse.budget;

public record FallbackRightOfUseSegmentFxRateOffsetAdjuster(double weight) implements FallbackRightOfUseSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(FallbackRightOfUseSegment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
