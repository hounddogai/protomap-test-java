package com.acme.finance.regreport.submission.exception;

/** Where a adaptive submission window is in its life cycle. */
public enum AdaptiveSubmissionWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveSubmissionWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
