package com.acme.finance.credit.exposure.exposuresnapshot;

/** Where a pending exposure target is in its life cycle. */
public enum PendingExposureTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PendingExposureTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
