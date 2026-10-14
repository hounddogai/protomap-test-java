package com.acme.finance.credit.exposure.exposuresnapshot;

/** Where a scheduled exposure snapshot is in its life cycle. */
public enum ScheduledExposureSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ScheduledExposureSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
