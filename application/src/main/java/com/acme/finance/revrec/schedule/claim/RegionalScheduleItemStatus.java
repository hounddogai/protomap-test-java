package com.acme.finance.revrec.schedule.claim;

/** Where a regional schedule item is in its life cycle. */
public enum RegionalScheduleItemStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    RegionalScheduleItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
