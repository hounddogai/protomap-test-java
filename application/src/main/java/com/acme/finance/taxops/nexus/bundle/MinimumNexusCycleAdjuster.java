package com.acme.finance.taxops.nexus.bundle;

public record MinimumNexusCycleAdjuster(double minimum) implements NexusCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
