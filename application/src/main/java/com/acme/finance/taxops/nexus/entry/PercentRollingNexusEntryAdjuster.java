package com.acme.finance.taxops.nexus.entry;

public record PercentRollingNexusEntryAdjuster(double percent) implements RollingNexusEntryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingNexusEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
