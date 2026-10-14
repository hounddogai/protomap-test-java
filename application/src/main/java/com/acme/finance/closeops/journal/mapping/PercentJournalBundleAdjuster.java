package com.acme.finance.closeops.journal.mapping;

public record PercentJournalBundleAdjuster(double percent) implements JournalBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
