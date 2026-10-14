package com.acme.finance.revrec.schedule.summary;

/** Where a primary schedule score is in its life cycle. */
public enum PrimaryScheduleScoreStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryScheduleScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
