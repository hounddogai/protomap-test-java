package com.acme.finance.taxops.nexus.plan;

public record MinimumNexusProfileAdjuster(double minimum) implements NexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
