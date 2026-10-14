package com.acme.finance.spendctl.receipt.agreement;

/** Where a receipt plan is in its life cycle. */
public enum ReceiptPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
