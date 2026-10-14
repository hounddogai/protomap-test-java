package com.acme.finance.revrec.schedule.defaultschedulenotice;

/** Where a schedule window is in its life cycle. */
public enum ScheduleWindowStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
