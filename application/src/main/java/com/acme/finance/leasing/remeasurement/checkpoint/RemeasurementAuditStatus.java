package com.acme.finance.leasing.remeasurement.checkpoint;

/** Where a remeasurement audit is in its life cycle. */
public enum RemeasurementAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RemeasurementAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
