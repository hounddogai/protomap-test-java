package com.acme.finance.closeops.elimination.eliminationpolicy;

public record MinimumFallbackEliminationExceptionAdjuster(double minimum) implements FallbackEliminationExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackEliminationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
