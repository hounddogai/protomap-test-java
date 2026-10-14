package com.acme.finance.regreport.submission.submissionadjustment;

/** Where a strict submission adjustment is in its life cycle. */
public enum StrictSubmissionAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictSubmissionAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
