package com.acme.finance.closeops.elimination.estimate;

public record CapEliminationScoreAdjuster(double cap) implements EliminationScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(EliminationScore item, double value) {
        return Math.min(value, cap);
    }
}
