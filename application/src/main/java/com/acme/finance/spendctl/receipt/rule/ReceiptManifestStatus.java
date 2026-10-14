package com.acme.finance.spendctl.receipt.rule;

/** Where a receipt manifest is in its life cycle. */
public enum ReceiptManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
