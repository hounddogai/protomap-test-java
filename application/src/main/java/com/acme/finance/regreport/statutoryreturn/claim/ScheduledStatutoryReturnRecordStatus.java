package com.acme.finance.regreport.statutoryreturn.claim;

/** Where a scheduled statutory return record is in its life cycle. */
public enum ScheduledStatutoryReturnRecordStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledStatutoryReturnRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
