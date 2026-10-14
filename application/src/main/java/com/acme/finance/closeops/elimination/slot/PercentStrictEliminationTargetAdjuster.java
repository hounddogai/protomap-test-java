package com.acme.finance.closeops.elimination.slot;

public record PercentStrictEliminationTargetAdjuster(double percent) implements StrictEliminationTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictEliminationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
