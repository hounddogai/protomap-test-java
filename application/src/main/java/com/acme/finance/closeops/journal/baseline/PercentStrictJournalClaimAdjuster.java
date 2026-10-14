package com.acme.finance.closeops.journal.baseline;

public record PercentStrictJournalClaimAdjuster(double percent) implements StrictJournalClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictJournalClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
