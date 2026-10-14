package com.acme.finance.leasing.rightofuse.segment;

public record RightOfUseSegmentCostOffsetAdjuster(double weight) implements RightOfUseSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RightOfUseSegment item, double value) {
        return value + item.getCost() * weight;
    }
}
