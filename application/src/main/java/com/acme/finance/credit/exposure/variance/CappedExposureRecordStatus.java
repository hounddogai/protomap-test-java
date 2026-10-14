package com.acme.finance.credit.exposure.variance;

/** Where a capped exposure record is in its life cycle. */
public enum CappedExposureRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    CappedExposureRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
