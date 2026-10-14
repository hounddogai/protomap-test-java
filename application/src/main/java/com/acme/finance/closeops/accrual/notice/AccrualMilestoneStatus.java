package com.acme.finance.closeops.accrual.notice;

/** Where a accrual milestone is in its life cycle. */
public enum AccrualMilestoneStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AccrualMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
