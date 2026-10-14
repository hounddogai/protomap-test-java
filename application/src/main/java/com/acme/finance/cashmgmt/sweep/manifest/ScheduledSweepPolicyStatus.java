package com.acme.finance.cashmgmt.sweep.manifest;

/** Where a scheduled sweep policy is in its life cycle. */
public enum ScheduledSweepPolicyStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledSweepPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
