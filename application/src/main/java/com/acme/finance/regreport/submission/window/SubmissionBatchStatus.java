package com.acme.finance.regreport.submission.window;

/** Where a submission batch is in its life cycle. */
public enum SubmissionBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SubmissionBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
