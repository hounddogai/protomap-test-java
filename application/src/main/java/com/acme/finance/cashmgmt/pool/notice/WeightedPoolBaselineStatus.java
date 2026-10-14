package com.acme.finance.cashmgmt.pool.notice;

/** Where a weighted pool baseline is in its life cycle. */
public enum WeightedPoolBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedPoolBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
