package com.acme.finance.revrec.schedule.group;

/** Where a schedule bundle is in its life cycle. */
public enum ScheduleBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduleBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
