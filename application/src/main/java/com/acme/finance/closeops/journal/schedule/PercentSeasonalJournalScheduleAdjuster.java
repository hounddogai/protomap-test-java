package com.acme.finance.closeops.journal.schedule;

public record PercentSeasonalJournalScheduleAdjuster(double percent) implements SeasonalJournalScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalJournalSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
