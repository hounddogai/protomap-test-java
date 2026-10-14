package com.acme.finance.spendctl.receipt.allocation;

/** Where a receipt claim is in its life cycle. */
public enum ReceiptClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReceiptClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
