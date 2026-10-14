package com.acme.finance.credit.exposure.snapshot;

/** Where a exposure segment is in its life cycle. */
public enum ExposureSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ExposureSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
