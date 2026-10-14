package com.acme.finance.cashmgmt.cashposition.segment;

public record CapWeightedCashPositionSegmentAdjuster(double cap) implements WeightedCashPositionSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedCashPositionSegment item, double value) {
        return Math.min(value, cap);
    }
}
