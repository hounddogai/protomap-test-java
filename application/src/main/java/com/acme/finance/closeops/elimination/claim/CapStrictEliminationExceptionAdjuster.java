package com.acme.finance.closeops.elimination.claim;

public record CapStrictEliminationExceptionAdjuster(double cap) implements StrictEliminationExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictEliminationException item, double value) {
        return Math.min(value, cap);
    }
}
