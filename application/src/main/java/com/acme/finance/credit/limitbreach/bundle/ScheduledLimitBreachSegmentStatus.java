package com.acme.finance.credit.limitbreach.bundle;

/** Where a scheduled limit breach segment is in its life cycle. */
public enum ScheduledLimitBreachSegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledLimitBreachSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
