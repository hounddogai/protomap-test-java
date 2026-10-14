package com.acme.finance.closeops.journal.metric;

public record PercentJournalDraftAdjuster(double percent) implements JournalDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
