package com.acme.finance.spendctl.policybreach.forecast;

/** Where a policy breach review is in its life cycle. */
public enum PolicyBreachReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
