package com.acme.finance.regreport.submission.profile;

/** Where a submission profile is in its life cycle. */
public enum SubmissionProfileStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    SubmissionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
