package com.acme.finance.regreport.filing.manualfilingcheckpoint;

/** Where a scheduled filing profile is in its life cycle. */
public enum ScheduledFilingProfileStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledFilingProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
