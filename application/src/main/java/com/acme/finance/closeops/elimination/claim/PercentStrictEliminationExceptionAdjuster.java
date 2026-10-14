package com.acme.finance.closeops.elimination.claim;

public record PercentStrictEliminationExceptionAdjuster(double percent) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
