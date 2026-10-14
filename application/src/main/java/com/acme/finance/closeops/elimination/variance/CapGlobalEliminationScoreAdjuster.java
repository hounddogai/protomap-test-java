package com.acme.finance.closeops.elimination.variance;

public record CapGlobalEliminationScoreAdjuster(double cap) implements GlobalEliminationScoreFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalEliminationScore item, double value) {
        return Math.min(value, cap);
    }
}
