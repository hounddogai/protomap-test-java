package com.acme.finance.closeops.elimination.eliminationpolicy;

public record CapFallbackEliminationExceptionAdjuster(double cap) implements FallbackEliminationExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackEliminationException item, double value) {
        return Math.min(value, cap);
    }
}
