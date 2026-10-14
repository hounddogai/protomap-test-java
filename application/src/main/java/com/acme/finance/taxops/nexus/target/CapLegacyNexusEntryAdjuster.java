package com.acme.finance.taxops.nexus.target;

public record CapLegacyNexusEntryAdjuster(double cap) implements LegacyNexusEntryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyNexusEntry item, double value) {
        return Math.min(value, cap);
    }
}
