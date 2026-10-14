package com.acme.finance.regreport.submission.summary;

/** Where a fallback submission override is in its life cycle. */
public enum FallbackSubmissionOverrideStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackSubmissionOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
