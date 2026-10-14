package com.acme.finance.cashmgmt.cashposition.checkpoint;

/** Where a scheduled cash position checkpoint is in its life cycle. */
public enum ScheduledCashPositionCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledCashPositionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
