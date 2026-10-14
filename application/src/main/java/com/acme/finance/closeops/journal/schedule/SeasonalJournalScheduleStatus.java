package com.acme.finance.closeops.journal.schedule;

/** Where a seasonal journal schedule is in its life cycle. */
public enum SeasonalJournalScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalJournalScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
