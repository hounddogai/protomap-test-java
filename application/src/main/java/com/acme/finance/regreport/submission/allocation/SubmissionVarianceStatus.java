package com.acme.finance.regreport.submission.allocation;

/** Where a submission variance is in its life cycle. */
public enum SubmissionVarianceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SubmissionVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
