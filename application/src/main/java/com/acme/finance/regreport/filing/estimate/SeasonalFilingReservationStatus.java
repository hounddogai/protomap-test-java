package com.acme.finance.regreport.filing.estimate;

/** Where a seasonal filing reservation is in its life cycle. */
public enum SeasonalFilingReservationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalFilingReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
