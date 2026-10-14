package com.acme.finance.credit.exposure.bundle;

/** Where a seasonal exposure reservation is in its life cycle. */
public enum SeasonalExposureReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalExposureReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
