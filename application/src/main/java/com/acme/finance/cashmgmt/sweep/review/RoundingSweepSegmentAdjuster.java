package com.acme.finance.cashmgmt.sweep.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepSegmentAdjuster(double step) implements SweepSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
