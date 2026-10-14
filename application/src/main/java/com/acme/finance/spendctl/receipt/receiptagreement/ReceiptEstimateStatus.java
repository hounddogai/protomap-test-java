package com.acme.finance.spendctl.receipt.receiptagreement;

/** Where a receipt estimate is in its life cycle. */
public enum ReceiptEstimateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
