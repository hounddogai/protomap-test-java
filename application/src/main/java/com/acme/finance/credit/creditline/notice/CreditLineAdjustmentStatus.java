package com.acme.finance.credit.creditline.notice;

/** Where a credit line adjustment is in its life cycle. */
public enum CreditLineAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CreditLineAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
