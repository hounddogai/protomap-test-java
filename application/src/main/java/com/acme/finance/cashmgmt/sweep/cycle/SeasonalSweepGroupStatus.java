package com.acme.finance.cashmgmt.sweep.cycle;

/** Where a seasonal sweep group is in its life cycle. */
public enum SeasonalSweepGroupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalSweepGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
