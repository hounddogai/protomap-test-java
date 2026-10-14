package com.acme.finance.closeops.elimination.segment;

public record PercentLegacyEliminationRollupAdjuster(double percent) implements LegacyEliminationRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyEliminationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
