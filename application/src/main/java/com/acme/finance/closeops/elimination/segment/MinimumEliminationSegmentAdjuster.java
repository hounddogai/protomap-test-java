package com.acme.finance.closeops.elimination.segment;

public record MinimumEliminationSegmentAdjuster(double minimum) implements EliminationSegmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(EliminationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
