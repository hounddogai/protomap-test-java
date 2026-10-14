package com.acme.finance.spendctl.purchasecard.policy;

/** Where a tiered purchase card exception is in its life cycle. */
public enum TieredPurchaseCardExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredPurchaseCardExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
