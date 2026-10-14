package com.acme.finance.cashmgmt.sweep.cycle;

/** Where a tiered sweep cycle is in its life cycle. */
public enum TieredSweepCycleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredSweepCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
