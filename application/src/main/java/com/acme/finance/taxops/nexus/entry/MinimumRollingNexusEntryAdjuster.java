package com.acme.finance.taxops.nexus.entry;

public record MinimumRollingNexusEntryAdjuster(double minimum) implements RollingNexusEntryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingNexusEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
