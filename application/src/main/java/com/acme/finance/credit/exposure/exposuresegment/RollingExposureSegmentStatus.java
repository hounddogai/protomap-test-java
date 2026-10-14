package com.acme.finance.credit.exposure.exposuresegment;

/** Where a rolling exposure segment is in its life cycle. */
public enum RollingExposureSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingExposureSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
