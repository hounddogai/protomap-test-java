package com.acme.finance.revrec.schedule.slot;

/** Where a strict schedule slot is in its life cycle. */
public enum StrictScheduleSlotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictScheduleSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
