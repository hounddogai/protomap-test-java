package com.acme.finance.regreport.submission.submissionrequest;

/** Where a weighted submission assignment is in its life cycle. */
public enum WeightedSubmissionAssignmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedSubmissionAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
