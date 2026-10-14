package com.acme.finance.closeops.elimination.claim;

public record PercentDefaultEliminationVarianceAdjuster(double percent) implements DefaultEliminationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultEliminationVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
