package com.acme.finance.closeops.journal.metric;

public record MinimumJournalDraftAdjuster(double minimum) implements JournalDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
