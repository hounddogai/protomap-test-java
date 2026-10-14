package com.acme.finance.credit.exposure.exposuresnapshot;

/** Where a exposure adjustment is in its life cycle. */
public enum ExposureAdjustmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ExposureAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
