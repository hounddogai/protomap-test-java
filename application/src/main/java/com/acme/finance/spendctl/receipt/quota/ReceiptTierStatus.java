package com.acme.finance.spendctl.receipt.quota;

/** Where a receipt tier is in its life cycle. */
public enum ReceiptTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
