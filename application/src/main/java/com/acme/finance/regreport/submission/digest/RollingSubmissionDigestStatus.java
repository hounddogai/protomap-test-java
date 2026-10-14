package com.acme.finance.regreport.submission.digest;

/** Where a rolling submission digest is in its life cycle. */
public enum RollingSubmissionDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingSubmissionDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
