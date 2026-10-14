package com.acme.finance.taxops.nexus.target;

public record MinimumLegacyNexusEntryAdjuster(double minimum) implements LegacyNexusEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyNexusEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
