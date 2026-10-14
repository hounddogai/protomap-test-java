package com.acme.finance.closeops.elimination.variance;

public record PercentPendingEliminationExceptionAdjuster(
        double percent) implements PendingEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingEliminationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
