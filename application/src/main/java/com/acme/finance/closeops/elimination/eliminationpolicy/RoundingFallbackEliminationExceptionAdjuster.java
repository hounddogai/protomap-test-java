package com.acme.finance.closeops.elimination.eliminationpolicy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackEliminationExceptionAdjuster(double step) implements FallbackEliminationExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackEliminationException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
