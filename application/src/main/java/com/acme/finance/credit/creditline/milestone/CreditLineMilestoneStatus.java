package com.acme.finance.credit.creditline.milestone;

/** Where a credit line milestone is in its life cycle. */
public enum CreditLineMilestoneStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CreditLineMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
