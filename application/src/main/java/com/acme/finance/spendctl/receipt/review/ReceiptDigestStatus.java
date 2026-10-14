package com.acme.finance.spendctl.receipt.review;

/** Where a receipt digest is in its life cycle. */
public enum ReceiptDigestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
