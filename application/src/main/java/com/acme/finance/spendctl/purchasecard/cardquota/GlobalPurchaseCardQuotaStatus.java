package com.acme.finance.spendctl.purchasecard.cardquota;

/** Where a global purchase card quota is in its life cycle. */
public enum GlobalPurchaseCardQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalPurchaseCardQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
