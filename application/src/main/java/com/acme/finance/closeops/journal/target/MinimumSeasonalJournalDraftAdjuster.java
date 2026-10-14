package com.acme.finance.closeops.journal.target;

public record MinimumSeasonalJournalDraftAdjuster(double minimum) implements SeasonalJournalDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalJournalDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
