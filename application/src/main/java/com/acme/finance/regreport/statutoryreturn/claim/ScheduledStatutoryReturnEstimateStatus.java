package com.acme.finance.regreport.statutoryreturn.claim;

/** Where a scheduled statutory return estimate is in its life cycle. */
public enum ScheduledStatutoryReturnEstimateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ScheduledStatutoryReturnEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
