package com.acme.finance.regreport.submission.submissionrequest;

/** Where a strict submission request is in its life cycle. */
public enum StrictSubmissionRequestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StrictSubmissionRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
