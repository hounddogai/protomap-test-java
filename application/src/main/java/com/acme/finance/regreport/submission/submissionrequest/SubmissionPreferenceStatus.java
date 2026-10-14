package com.acme.finance.regreport.submission.submissionrequest;

/** Where a submission preference is in its life cycle. */
public enum SubmissionPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SubmissionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
