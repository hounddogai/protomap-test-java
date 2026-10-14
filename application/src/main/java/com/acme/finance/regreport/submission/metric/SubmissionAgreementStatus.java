package com.acme.finance.regreport.submission.metric;

/** Where a submission agreement is in its life cycle. */
public enum SubmissionAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SubmissionAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
