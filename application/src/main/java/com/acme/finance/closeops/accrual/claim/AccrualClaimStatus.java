package com.acme.finance.closeops.accrual.claim;

/** Where a accrual claim is in its life cycle. */
public enum AccrualClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AccrualClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
