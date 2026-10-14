package com.acme.finance.regreport.submission.submissionbudget;

/** Where a submission threshold is in its life cycle. */
public enum SubmissionThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SubmissionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
