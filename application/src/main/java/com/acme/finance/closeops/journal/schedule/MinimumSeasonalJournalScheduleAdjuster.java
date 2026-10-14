package com.acme.finance.closeops.journal.schedule;

public record MinimumSeasonalJournalScheduleAdjuster(double minimum) implements SeasonalJournalScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalJournalSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
