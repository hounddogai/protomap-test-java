package com.acme.finance.regreport.submission.reservation;

/** Where a submission group is in its life cycle. */
public enum SubmissionGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SubmissionGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
