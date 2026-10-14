package com.acme.finance.closeops.elimination.audit;

public record PercentEliminationGroupAdjuster(double percent) implements EliminationGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
