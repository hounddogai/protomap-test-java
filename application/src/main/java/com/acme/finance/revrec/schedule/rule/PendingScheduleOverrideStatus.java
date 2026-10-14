package com.acme.finance.revrec.schedule.rule;

/** Where a pending schedule override is in its life cycle. */
public enum PendingScheduleOverrideStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingScheduleOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
