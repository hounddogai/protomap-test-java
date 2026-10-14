package com.acme.finance.spendctl.receipt.receiptquota;

/** Where a capped receipt quota is in its life cycle. */
public enum CappedReceiptQuotaStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedReceiptQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
