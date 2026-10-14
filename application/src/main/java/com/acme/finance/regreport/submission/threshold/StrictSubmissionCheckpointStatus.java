package com.acme.finance.regreport.submission.threshold;

/** Where a strict submission checkpoint is in its life cycle. */
public enum StrictSubmissionCheckpointStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictSubmissionCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
