package com.acme.finance.regreport.submission.adjustment;

/** Where a submission plan is in its life cycle. */
public enum SubmissionPlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SubmissionPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
