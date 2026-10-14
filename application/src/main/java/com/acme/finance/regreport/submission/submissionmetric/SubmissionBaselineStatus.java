package com.acme.finance.regreport.submission.submissionmetric;

/** Where a submission baseline is in its life cycle. */
public enum SubmissionBaselineStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SubmissionBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
