package com.acme.finance.regreport.submission.threshold;

/** Where a pending submission override is in its life cycle. */
public enum PendingSubmissionOverrideStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingSubmissionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
