package com.acme.finance.closeops.elimination.eliminationdraft;

public record CapStrictEliminationSegmentAdjuster(double cap) implements StrictEliminationSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictEliminationSegment item, double value) {
        return Math.min(value, cap);
    }
}
