package com.acme.finance.closeops.elimination.segment;

public record CapEliminationSegmentAdjuster(double cap) implements EliminationSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationSegment item, double value) {
        return Math.min(value, cap);
    }
}
