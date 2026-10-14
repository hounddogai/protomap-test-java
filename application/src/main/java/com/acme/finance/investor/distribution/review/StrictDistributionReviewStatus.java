package com.acme.finance.investor.distribution.review;

/** Where a strict distribution review is in its life cycle. */
public enum StrictDistributionReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictDistributionReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
