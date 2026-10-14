package com.acme.finance.closeops.journal.schedule;

/** One step of the seasonal journal schedule calculation. */
public interface SeasonalJournalScheduleModifier {
    String describe();

    double adjust(SeasonalJournalSchedule item, double value);
}
