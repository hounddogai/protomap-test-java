package com.acme.finance.closeops.elimination.policy;

public record PercentEliminationRollupAdjuster(double percent) implements EliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
