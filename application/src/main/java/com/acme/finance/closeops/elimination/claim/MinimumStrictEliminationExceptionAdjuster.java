package com.acme.finance.closeops.elimination.claim;

public record MinimumStrictEliminationExceptionAdjuster(double minimum) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
