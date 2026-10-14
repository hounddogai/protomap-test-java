package com.acme.finance.closeops.journal.target;

public record CapSeasonalJournalBundleAdjuster(double cap) implements SeasonalJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalJournalBundle item, double value) {
        return Math.min(value, cap);
    }
}
