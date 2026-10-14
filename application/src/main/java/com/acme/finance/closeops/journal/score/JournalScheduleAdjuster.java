package com.acme.finance.closeops.journal.score;

/** One step of the journal schedule calculation. */
public interface JournalScheduleAdjuster {
    String describe();

    double adjust(JournalSchedule item, double value);
}
