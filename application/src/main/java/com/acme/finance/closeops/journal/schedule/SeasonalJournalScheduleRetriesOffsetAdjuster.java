package com.acme.finance.closeops.journal.schedule;

public record SeasonalJournalScheduleRetriesOffsetAdjuster(double weight) implements SeasonalJournalScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(SeasonalJournalSchedule item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
