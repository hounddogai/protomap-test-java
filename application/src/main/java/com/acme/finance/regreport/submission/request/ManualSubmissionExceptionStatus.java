package com.acme.finance.regreport.submission.request;

/** Where a manual submission exception is in its life cycle. */
public enum ManualSubmissionExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualSubmissionExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
