package com.acme.finance.revrec.schedule.variance;

/** Where a schedule slot is in its life cycle. */
public enum ScheduleSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
