package com.acme.finance.regreport.submission.submissionrequest;

/** Where a adaptive submission threshold is in its life cycle. */
public enum AdaptiveSubmissionThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveSubmissionThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
