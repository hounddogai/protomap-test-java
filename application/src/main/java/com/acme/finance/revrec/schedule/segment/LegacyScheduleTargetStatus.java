package com.acme.finance.revrec.schedule.segment;

/** Where a legacy schedule target is in its life cycle. */
public enum LegacyScheduleTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyScheduleTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
