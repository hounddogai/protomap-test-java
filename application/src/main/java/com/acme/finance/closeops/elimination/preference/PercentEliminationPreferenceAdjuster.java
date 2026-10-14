package com.acme.finance.closeops.elimination.preference;

public record PercentEliminationPreferenceAdjuster(double percent) implements EliminationPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
