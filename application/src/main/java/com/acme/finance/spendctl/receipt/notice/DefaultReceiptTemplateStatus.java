package com.acme.finance.spendctl.receipt.notice;

/** Where a default receipt template is in its life cycle. */
public enum DefaultReceiptTemplateStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    DefaultReceiptTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
