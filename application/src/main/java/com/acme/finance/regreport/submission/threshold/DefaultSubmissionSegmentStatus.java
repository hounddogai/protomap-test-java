package com.acme.finance.regreport.submission.threshold;

/** Where a default submission segment is in its life cycle. */
public enum DefaultSubmissionSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultSubmissionSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
