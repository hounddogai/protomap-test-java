package com.acme.finance.closeops.journal.target;

public record CapSeasonalJournalDraftAdjuster(double cap) implements SeasonalJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalJournalDraft item, double value) {
        return Math.min(value, cap);
    }
}
