package com.acme.finance.regreport.submission.milestone;

/** Where a submission milestone is in its life cycle. */
public enum SubmissionMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SubmissionMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
