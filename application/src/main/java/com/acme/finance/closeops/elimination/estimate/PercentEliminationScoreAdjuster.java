package com.acme.finance.closeops.elimination.estimate;

public record PercentEliminationScoreAdjuster(double percent) implements EliminationScoreModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
