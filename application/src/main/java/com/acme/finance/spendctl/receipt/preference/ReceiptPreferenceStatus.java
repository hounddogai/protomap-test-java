package com.acme.finance.spendctl.receipt.preference;

/** Where a receipt preference is in its life cycle. */
public enum ReceiptPreferenceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
