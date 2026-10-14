package com.acme.finance.revrec.billing.cycle;

/** Where a billing cycle is in its life cycle. */
public enum BillingCycleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BillingCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
