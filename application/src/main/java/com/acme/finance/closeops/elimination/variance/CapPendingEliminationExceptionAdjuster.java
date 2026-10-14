package com.acme.finance.closeops.elimination.variance;

public record CapPendingEliminationExceptionAdjuster(double cap) implements PendingEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingEliminationException item, double value) {
        return Math.min(value, cap);
    }
}
