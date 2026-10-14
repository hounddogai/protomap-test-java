package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedCashPositionSegmentAdjuster(double step) implements WeightedCashPositionSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedCashPositionSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
