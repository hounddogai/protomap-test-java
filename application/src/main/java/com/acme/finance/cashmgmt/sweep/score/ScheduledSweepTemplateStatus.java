package com.acme.finance.cashmgmt.sweep.score;

/** Where a scheduled sweep template is in its life cycle. */
public enum ScheduledSweepTemplateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledSweepTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
