package com.acme.finance.revrec.billing.quota;

/** Where a billing threshold is in its life cycle. */
public enum BillingThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BillingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
