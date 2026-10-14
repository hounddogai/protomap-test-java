package com.acme.finance.spendctl.receipt.receiptagreement;

/** Where a receipt mapping is in its life cycle. */
public enum ReceiptMappingStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReceiptMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
