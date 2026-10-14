package com.acme.finance.credit.limitbreach.bundle;

public record CapFallbackLimitBreachCheckpointAdjuster(double cap) implements FallbackLimitBreachCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackLimitBreachCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
