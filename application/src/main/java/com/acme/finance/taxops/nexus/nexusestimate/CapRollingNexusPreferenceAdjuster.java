package com.acme.finance.taxops.nexus.nexusestimate;

public record CapRollingNexusPreferenceAdjuster(double cap) implements RollingNexusPreferenceFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingNexusPreference item, double value) {
        return Math.min(value, cap);
    }
}
