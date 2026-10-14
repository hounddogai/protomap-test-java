package com.acme.finance.taxops.nexus.proposal;

public record MinimumNexusEntryAdjuster(double minimum) implements NexusEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
