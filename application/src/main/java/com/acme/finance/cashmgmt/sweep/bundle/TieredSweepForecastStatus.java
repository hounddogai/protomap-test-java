package com.acme.finance.cashmgmt.sweep.bundle;

/** Where a tiered sweep forecast is in its life cycle. */
public enum TieredSweepForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    TieredSweepForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
