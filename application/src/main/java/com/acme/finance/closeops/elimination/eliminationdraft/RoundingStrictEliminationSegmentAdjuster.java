package com.acme.finance.closeops.elimination.eliminationdraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictEliminationSegmentAdjuster(double step) implements StrictEliminationSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictEliminationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
