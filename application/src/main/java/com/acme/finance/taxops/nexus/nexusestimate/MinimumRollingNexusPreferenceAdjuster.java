package com.acme.finance.taxops.nexus.nexusestimate;

public record MinimumRollingNexusPreferenceAdjuster(double minimum) implements RollingNexusPreferenceFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingNexusPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
