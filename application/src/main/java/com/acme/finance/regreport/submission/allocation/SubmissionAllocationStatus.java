package com.acme.finance.regreport.submission.allocation;

/** Where a submission allocation is in its life cycle. */
public enum SubmissionAllocationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SubmissionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
