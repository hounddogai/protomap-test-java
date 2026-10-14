package com.acme.finance.closeops.journal.score;

public record PercentJournalScheduleAdjuster(double percent) implements JournalScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
