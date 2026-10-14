package com.acme.finance.taxops.nexus.proposal;

public record PercentNexusEntryAdjuster(double percent) implements NexusEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
