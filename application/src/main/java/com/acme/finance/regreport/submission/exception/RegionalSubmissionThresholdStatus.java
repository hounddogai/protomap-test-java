package com.acme.finance.regreport.submission.exception;

/** Where a regional submission threshold is in its life cycle. */
public enum RegionalSubmissionThresholdStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalSubmissionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
