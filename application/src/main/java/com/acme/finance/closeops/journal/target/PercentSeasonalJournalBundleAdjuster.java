package com.acme.finance.closeops.journal.target;

public record PercentSeasonalJournalBundleAdjuster(double percent) implements SeasonalJournalBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalJournalBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
