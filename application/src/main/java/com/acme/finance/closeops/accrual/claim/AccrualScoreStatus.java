package com.acme.finance.closeops.accrual.claim;

/** Where a accrual score is in its life cycle. */
public enum AccrualScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AccrualScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
