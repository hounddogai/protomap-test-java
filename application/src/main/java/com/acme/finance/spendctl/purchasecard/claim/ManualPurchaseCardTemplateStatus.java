package com.acme.finance.spendctl.purchasecard.claim;

/** Where a manual purchase card template is in its life cycle. */
public enum ManualPurchaseCardTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualPurchaseCardTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
