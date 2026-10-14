package com.acme.finance.spendctl.spendlimit.bundle;

/** Where a scheduled spend limit milestone is in its life cycle. */
public enum ScheduledSpendLimitMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledSpendLimitMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
