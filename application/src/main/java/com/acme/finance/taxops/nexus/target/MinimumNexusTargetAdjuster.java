package com.acme.finance.taxops.nexus.target;

public record MinimumNexusTargetAdjuster(double minimum) implements NexusTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
