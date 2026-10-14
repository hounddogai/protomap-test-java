package com.acme.finance.regreport.submission.exception;

/** Where a strict submission exception is in its life cycle. */
public enum StrictSubmissionExceptionStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictSubmissionExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
