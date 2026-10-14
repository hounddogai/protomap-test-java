package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackLimitBreachCheckpointAdjuster(double step) implements FallbackLimitBreachCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackLimitBreachCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
