package com.acme.finance.regreport.submission.target;

/** Where a rolling submission reservation is in its life cycle. */
public enum RollingSubmissionReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingSubmissionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
