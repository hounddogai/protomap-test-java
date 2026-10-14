package com.acme.finance.spendctl.receipt.preference;

/** Where a receipt template is in its life cycle. */
public enum ReceiptTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ReceiptTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
