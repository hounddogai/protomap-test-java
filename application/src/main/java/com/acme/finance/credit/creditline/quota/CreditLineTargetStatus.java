package com.acme.finance.credit.creditline.quota;

/** Where a credit line target is in its life cycle. */
public enum CreditLineTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CreditLineTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
