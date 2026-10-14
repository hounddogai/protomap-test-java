package com.acme.finance.closeops.journal.journalpreference;

public record StrictJournalPreferenceWindowDaysOffsetAdjuster(double weight) implements StrictJournalPreferenceStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(StrictJournalPreference item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
