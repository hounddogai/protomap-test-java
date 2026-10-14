package com.acme.finance.spendctl.purchasecard.budget;

/** Where a purchase card budget is in its life cycle. */
public enum PurchaseCardBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PurchaseCardBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
