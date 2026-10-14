package com.acme.finance.leasing.remeasurement.rule;

/** Where a capped remeasurement baseline is in its life cycle. */
public enum CappedRemeasurementBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedRemeasurementBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
