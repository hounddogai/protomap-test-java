package com.acme.finance.taxops.nexus.nexusestimate;

public record MinimumNexusBundleAdjuster(double minimum) implements NexusBundleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
