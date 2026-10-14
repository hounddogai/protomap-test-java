package com.acme.finance.cashmgmt.sweep.review;

public record MinimumSweepSegmentAdjuster(double minimum) implements SweepSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
