package com.acme.finance.closeops.journal.schedule;

public record PercentLegacyJournalDraftAdjuster(double percent) implements LegacyJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyJournalDraft item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
