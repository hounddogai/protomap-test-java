package com.acme.finance.taxops.nexus.score;

public record PercentPendingNexusEntryAdjuster(double percent) implements PendingNexusEntryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingNexusEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
