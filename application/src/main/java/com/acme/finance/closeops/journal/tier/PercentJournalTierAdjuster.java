package com.acme.finance.closeops.journal.tier;

public record PercentJournalTierAdjuster(double percent) implements JournalTierModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
