package com.acme.finance.closeops.elimination.variance;

public record MinimumPendingEliminationExceptionAdjuster(
        double minimum) implements PendingEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingEliminationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
