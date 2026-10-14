package com.acme.finance.spendctl.receipt.rollingreceiptquota;

/** Where a fallback receipt quota is in its life cycle. */
public enum FallbackReceiptQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackReceiptQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
