package com.acme.finance.closeops.elimination.segment;

public record PercentEliminationBundleAdjuster(double percent) implements EliminationBundleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
