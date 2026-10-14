package com.acme.finance.closeops.journal.score;

public record MinimumJournalScheduleAdjuster(double minimum) implements JournalScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
