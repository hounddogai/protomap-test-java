package com.acme.finance.closeops.journal.journalpreference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictJournalPreferenceAdjuster(double step) implements StrictJournalPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictJournalPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
