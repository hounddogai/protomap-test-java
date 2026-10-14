package com.acme.finance.revrec.performanceobligation.milestone;

/** Where a performance obligation snapshot is in its life cycle. */
public enum PerformanceObligationSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PerformanceObligationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
