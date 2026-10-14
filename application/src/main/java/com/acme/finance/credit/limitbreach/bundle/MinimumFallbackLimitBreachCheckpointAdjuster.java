package com.acme.finance.credit.limitbreach.bundle;

public record MinimumFallbackLimitBreachCheckpointAdjuster(
        double minimum) implements FallbackLimitBreachCheckpointStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackLimitBreachCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
