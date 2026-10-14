package com.acme.finance.regreport.submission.window;

/** Where a submission exception is in its life cycle. */
public enum SubmissionExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SubmissionExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
