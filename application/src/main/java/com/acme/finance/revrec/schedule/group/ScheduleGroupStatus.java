package com.acme.finance.revrec.schedule.group;

/** Where a schedule group is in its life cycle. */
public enum ScheduleGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
