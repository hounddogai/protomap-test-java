package com.acme.finance.credit.exposure.exposuresnapshot;

/** Where a regional exposure snapshot is in its life cycle. */
public enum RegionalExposureSnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RegionalExposureSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
