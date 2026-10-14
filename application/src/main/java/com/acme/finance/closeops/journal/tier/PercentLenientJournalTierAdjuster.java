package com.acme.finance.closeops.journal.tier;

public record PercentLenientJournalTierAdjuster(double percent) implements LenientJournalTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientJournalTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
