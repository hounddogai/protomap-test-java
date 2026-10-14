package com.acme.finance.spendctl.policybreach.review;

/** Where a seasonal policy breach review is in its life cycle. */
public enum SeasonalPolicyBreachReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SeasonalPolicyBreachReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
