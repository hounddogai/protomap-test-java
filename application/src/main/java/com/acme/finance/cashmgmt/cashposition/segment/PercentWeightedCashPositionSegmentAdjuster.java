package com.acme.finance.cashmgmt.cashposition.segment;

public record PercentWeightedCashPositionSegmentAdjuster(double percent) implements WeightedCashPositionSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedCashPositionSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
